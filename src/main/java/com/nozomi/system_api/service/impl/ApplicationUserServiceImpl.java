package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.dto.request.RequestApplicationUserDTO;
import com.nozomi.system_api.dto.request.RequestApplicationUserPasswordResetDTO;
import com.nozomi.system_api.dto.response.ResponseApplicationUserDTO;
import com.nozomi.system_api.dto.response.ResponseApplicationUserRoleDTO;
import com.nozomi.system_api.dto.response.paginate.PaginateApplicationUserDTO;
import com.nozomi.system_api.entity.ApplicationUser;
import com.nozomi.system_api.entity.ApplicationUserAvatar;
import com.nozomi.system_api.entity.UserRole;
import com.nozomi.system_api.exception.BadRequestException;
import com.nozomi.system_api.exception.DuplicateEntryException;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.config.JwtConfig;
import com.nozomi.system_api.repository.ApplicationUserAvatarRepository;
import com.nozomi.system_api.repository.ApplicationUserRepository;
import com.nozomi.system_api.repository.UserRoleRepository;
import com.nozomi.system_api.security.SupportSpringApplicationUser;
import com.nozomi.system_api.service.ApplicationUserService;
import com.nozomi.system_api.service.EmailService;
import com.nozomi.system_api.util.FileDataHandler;
import com.nozomi.system_api.util.OTPGenerator;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.crypto.SecretKey;

import static com.nozomi.system_api.security.ApplicationUserRole.ADMIN;
import static com.nozomi.system_api.security.ApplicationUserRole.STUDENT;
import static com.nozomi.system_api.security.ApplicationUserRole.TRAINER;

import java.io.IOException;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class ApplicationUserServiceImpl implements ApplicationUserService {

    private final ApplicationUserRepository applicationUserRepository;
    private final ApplicationUserAvatarRepository applicationUserAvatarRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtConfig jwtConfig;
    private final SecretKey secretKey;
    private final OTPGenerator otpGenerator;
    private final EmailService emailService;
    private final FileDataHandler fileDataHandler;


    @Override
    public void create(RequestApplicationUserDTO dto) {
        if ( applicationUserRepository.findByUsername(dto.getUsername()).isPresent()) throw new DuplicateEntryException(String.format("user with email (%s) is exists", dto.getUsername()));
        if ( applicationUserRepository.findByPhoneNumber(dto.getPhoneNumber()).isPresent()) throw new DuplicateEntryException(String.format("user with phone (%s) is exists", dto.getPhoneNumber()));
        applicationUserRepository.save(createApplicationUser(dto));

        System.out.println(dto.getPassword()); // testing

    }

    @Override
    public void update(RequestApplicationUserDTO dto, String userId) {
        ApplicationUser selectedUser = applicationUserRepository.findById(userId).orElseThrow(() -> new EntryNotFoundException("User not found"));

        if (applicationUserRepository.findByUsername(dto.getUsername()).isPresent() && !selectedUser.getPhoneNumber().equals(dto.getPhoneNumber()))
            throw new DuplicateEntryException(String.format("user with phone (%s) is exists", dto.getPhoneNumber()));


        selectedUser.setFullName(dto.getFullName());
        selectedUser.setPhoneNumber(dto.getPhoneNumber());
        selectedUser.setCountryCode(dto.getCountryCode());

        applicationUserRepository.save(selectedUser);
    }

    @Override
    public void initializeAdmin() throws IOException {

        if (applicationUserRepository.findByUsername("hasikasandaruwan@nozomi.com").isPresent()) return;
        Set<UserRole> selectedRoles = new HashSet<>();
        selectedRoles.add(userRoleRepository.findByRoleName("ADMIN").orElseThrow(() -> new EntryNotFoundException("admin role not found")));

        applicationUserRepository.save(
                ApplicationUser.builder()
                        .userId(UUID.randomUUID().toString())
                        .username("hasikasandaruwan@nozomi.com")
                        .password(passwordEncoder.encode("Hasika@1995"))
                        .fullName("Hasika Sandaruwan")
                        .phoneNumber("760000000")
                        .countryCode("+94")
                        .createdDate(Instant.now())
                        .roles(selectedRoles)
                        .isAccountNonExpired(true)
                        .isAccountNonLocked(true)
                        .isCredentialsNonExpired(true)
                        .isEnabled(true).build()
        );
    }

    @Override
    public ApplicationUser findById(String userId) {
        return applicationUserRepository.findById(userId).orElseThrow(() -> new EntryNotFoundException(String.format("user %s not found", userId)));

    }

    @Override
    public PaginateApplicationUserDTO findAll(String searchText, int pageNumber, int pageSize) {
        Page<ApplicationUser> applicationUsers = applicationUserRepository.searchUsers(searchText, PageRequest.of(pageNumber, pageSize));

        return PaginateApplicationUserDTO.builder()
                .count(applicationUsers.getTotalElements())
                .dataList(applicationUsers.getContent().stream().map(this::mapToResponseApplicationUserDTO).collect(Collectors.toList()))
                .build();
    }


    @Override
    public void changeStatus(boolean status, String username, String tokenHeader) {

    }

    @Override
    public ResponseApplicationUserDTO findData(String tokenHeader) {
        String realToken = tokenHeader.replace(jwtConfig.getTokenPrefix(), "");

        Jws<Claims> claims = Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(realToken);

        String username = claims.getBody().getSubject();

        ApplicationUser applicationUser = applicationUserRepository.findByUsername(username).orElseThrow(() -> new EntryNotFoundException(String.format("username %s not found", username)));

        return ResponseApplicationUserDTO.builder()
                .username(applicationUser.getUsername())
                .fullName(applicationUser.getFullName())
                .roles(applicationUser.getRoles().stream().map(userRole -> ResponseApplicationUserRoleDTO.builder().role(userRole.getRoleName()).build()).toList())
                .build();
    }

    @Override
    public void forgotPasswordSendVerificationCode(String email) {
        ApplicationUser applicationUser = applicationUserRepository.findByUsername(email).orElseThrow(() -> new EntryNotFoundException(String.format("Unable to find any users associated with the provided email address %s.  Please check your credentials and try again.", email)));

        String code = otpGenerator.generateOTP(4);

        applicationUser.setOtp(code);

        applicationUserRepository.save(applicationUser);

        emailService.sendPasswordResetVerificationCode(applicationUser.getUsername(), "Verify Your Email Address for System Access", code);


    }

    @Override
    public boolean verifyReset(String otp, String email) {
            if (email == null || otp == null || otp.isEmpty()) return false;
            ApplicationUser selectedApplicationUser = applicationUserRepository.findByUsername(email)
                    .orElseThrow(() -> new EntryNotFoundException("Unable to find any users associated with the provided email address."));

            return selectedApplicationUser.getOtp() != null && selectedApplicationUser.getOtp().equals(otp);
    }


    @Override
    public boolean passwordReset(RequestApplicationUserPasswordResetDTO dto) {
        Optional<ApplicationUser> selectedUserObj = applicationUserRepository.findByUsername(dto.getEmail());
        if (selectedUserObj.isPresent()) {
            ApplicationUser systemUser = selectedUserObj.get();
            if (selectedUserObj.get().getOtp().equals(dto.getCode())) {
                systemUser.setPassword(passwordEncoder.encode(dto.getPassword()));
                applicationUserRepository.save(systemUser);
                return true;
            }

            throw new BadRequestException("Something went wrong with the OTP, Please try again");

        }
        throw new EntryNotFoundException("Unable to find any users associated with the provided email address.");
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        ApplicationUser applicationUser = applicationUserRepository.findByUsername(username).orElseThrow(() -> new EntryNotFoundException(String.format("username %s not found", username)));

        Set<SimpleGrantedAuthority> grantedAuthorities = new HashSet<>();

        for (UserRole u : applicationUser.getRoles()) {
            if (u.getRoleName().equals("ADMIN")) {
                grantedAuthorities.addAll(ADMIN.grantedAuthorities());
            }
            if (u.getRoleName().equals("TRAINER")) {
                grantedAuthorities.addAll(TRAINER.grantedAuthorities());
            }
            if (u.getRoleName().equals("STUDENT")) {
                grantedAuthorities.addAll(STUDENT.grantedAuthorities());
            }
        }

        return SupportSpringApplicationUser.builder()
                .userId(applicationUser.getUserId())
                .username(applicationUser.getUsername())
                .password(applicationUser.getPassword())
                .isAccountNonLocked(applicationUser.isAccountNonLocked())
                .isAccountNonExpired(applicationUser.isAccountNonExpired())
                .isCredentialsNonExpired(applicationUser.isCredentialsNonExpired())
                .isEnabled(applicationUser.isEnabled())
                .authorities(grantedAuthorities)
                .build();
    }

    @Override
    public void delete(String userId) {
        applicationUserRepository.findById(userId).orElseThrow(() -> new EntryNotFoundException(String.format("username %s not found", userId)));
        userRoleRepository.deleteById(userId);
    }

    @Override
    public ResponseApplicationUserDTO getApplicationUserByUsername(String username) {
        ApplicationUser applicationUser = applicationUserRepository.findByUsername(username).orElseThrow(() -> new EntryNotFoundException(String.format("username %s not found", username)));
        Optional<ApplicationUserAvatar> applicationUserAvatar = applicationUserAvatarRepository.findApplicationUserAvatarByApplicationUserUserId(applicationUser.getUserId());
        return ResponseApplicationUserDTO.builder()
                .username(applicationUser.getUsername())
                .fullName(applicationUser.getFullName())
                .avatarUrl(applicationUserAvatar.map(userAvatar -> fileDataHandler.byteArrayToString(userAvatar.getResourceUrl())).orElse(null))
                .roles(applicationUser.getRoles().stream().map(userRole -> ResponseApplicationUserRoleDTO.builder().role(userRole.getRoleName()).build()).toList())
                .build();
    }

    @Override
    public ResponseApplicationUserDTO getApplicationUserByUsername(OAuth2User oAuth2User) {

        String username = oAuth2User.getAttribute("email");
        String picture = oAuth2User.getAttribute("picture");

        ApplicationUser applicationUser = applicationUserRepository.findByUsername(username).orElseThrow(() -> new EntryNotFoundException(String.format("username %s not found", username)));
        return ResponseApplicationUserDTO.builder()
                .username(applicationUser.getUsername())
                .fullName(applicationUser.getFullName())
                .avatarUrl(picture)
                .roles(applicationUser.getRoles().stream().map(userRole -> ResponseApplicationUserRoleDTO.builder().role(userRole.getRoleName()).build()).toList())
                .build();
    }

    @Override
    public ApplicationUser processOAuthPostLogin(OAuth2User oAuth2User) {

        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        Set<UserRole> userRoles = new HashSet<>();
        userRoles.add(userRoleRepository.findByRoleName("STUDENT").orElseThrow(() -> new EntryNotFoundException("role %STUDENT not found")));


        return applicationUserRepository.findByUsername(email)
                .orElseGet(() -> {
                    ApplicationUser newUser = ApplicationUser.builder()
                            .userId(UUID.randomUUID().toString())
                            .username(email)
                            .password(passwordEncoder.encode(UUID.randomUUID().toString()))
                            .fullName(name)
                            .oauthUser(true)
                            .createdDate(Instant.now())
                            .roles(userRoles)
                            .isAccountNonExpired(true)
                            .isAccountNonLocked(true)
                            .isCredentialsNonExpired(true)
                            .isEnabled(true)
                            .build();

                    return applicationUserRepository.save(newUser);

                });
    }

    @Override
    public List<ResponseApplicationUserRoleDTO> findUserRoleByUsername(String username) {
        applicationUserRepository.findByUsername(username).orElseThrow(() -> new EntryNotFoundException("User not found"));

        return applicationUserRepository.findRolesByUsername(username).stream().map(
                role -> ResponseApplicationUserRoleDTO.builder()
                .propertyId(role.getRoleId())
                .role(role.getRoleName())
                .build()
        ).collect(Collectors.toList());


    }


    private ApplicationUser createApplicationUser(RequestApplicationUserDTO dto)  {
        if (dto == null) throw new BadRequestException("something went wrong..");

        Set<UserRole> userRoles = new HashSet<>();

        userRoles.add(userRoleRepository.findByRoleName(dto.getRole()).orElseThrow(() -> new EntryNotFoundException(String.format("role %s not found", dto.getRole()))));

        return ApplicationUser.builder()
                .userId(UUID.randomUUID().toString())
                .username(dto.getUsername().trim())
                .password(passwordEncoder.encode(dto.getPassword()))
                .fullName(dto.getFullName().trim())
                .oauthUser(false)
                .countryCode(dto.getCountryCode().trim())
                .phoneNumber(dto.getPhoneNumber().trim().startsWith("0")?dto.getPhoneNumber().trim().replaceFirst("0",""):dto.getPhoneNumber().trim())
                .createdDate(Instant.now())
                .roles(userRoles)
                .isAccountNonExpired(true)
                .isAccountNonLocked(true)
                .isCredentialsNonExpired(true)
                .isEnabled(true).build();

    }

    private ResponseApplicationUserDTO mapToResponseApplicationUserDTO(ApplicationUser applicationUser) {
        return ResponseApplicationUserDTO.builder()
                .username(applicationUser.getUsername())
                .fullName(applicationUser.getFullName())
                .roles(applicationUser.getRoles().stream().map(
                        userRole -> ResponseApplicationUserRoleDTO.builder()
                                .role(userRole.getRoleName())
                                .build()).toList())
                .build();
    }

}
