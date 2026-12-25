package com.bookingcar.identityservice.service;

import com.bookingcar.RoleCode;
import com.bookingcar.dto.request.identity.UserCreationRequest;
import com.bookingcar.dto.request.identity.UserUpdateRequest;
import com.bookingcar.dto.response.identity.UserResponse;
import com.bookingcar.exception.AppException;
import com.bookingcar.exception.ErrorCode;
import com.bookingcar.identityservice.entity.Customer;
import com.bookingcar.identityservice.entity.Driver;
import com.bookingcar.identityservice.entity.Role;
import com.bookingcar.identityservice.entity.User;
import com.bookingcar.identityservice.mapper.UserMapper;
import com.bookingcar.identityservice.repository.CustomerRepository;
import com.bookingcar.identityservice.repository.DriverRepository;
import com.bookingcar.identityservice.repository.RoleRepository;
import com.bookingcar.identityservice.repository.UserRepository;
import jakarta.validation.constraints.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final CustomerRepository customerRepository;
    private final DriverRepository driverRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Transactional
    public UserResponse register(UserCreationRequest userCreationRequest) {
        validateRegistration(userCreationRequest);
        Role role = getRegistratiionRole(userCreationRequest.getRole());
        User savedUser = createUser(userCreationRequest, role);
        switch (userCreationRequest.getRole()) {
            case CUSTOMER -> createCustomerProfile(savedUser, userCreationRequest);
            case DRIVER -> createDriverProfile(savedUser, userCreationRequest);
            default -> throw new AppException(ErrorCode.ROLE_INVALID);
        }
        UserResponse userResponse = userMapper.toUserResponse(savedUser);
        userResponse.setFirstName(userCreationRequest.getFirstName());
        userResponse.setLastName(userCreationRequest.getLastName());
        return userResponse;
    }

    public void validateRegistration(UserCreationRequest userCreationRequest) {
        String email = normalizeEmail(userCreationRequest.getEmail());
        String username = normalizeUsername(userCreationRequest.getUsername());
        String phone = normalizePhone(userCreationRequest.getPhoneNumber());

        if (userCreationRequest.getRole() == null) {
            throw new AppException(ErrorCode.ROLE_NOT_EXISTED);
        }

        if (userCreationRequest.getRole() == RoleCode.ADMIN) {
            throw new AppException(ErrorCode.ROLE_INVALID);
        }

        if (userRepository.existsByUsernameIgnoreCase(username)) {
            throw new AppException(ErrorCode.USER_EXISTED);
        }

        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new AppException(ErrorCode.USER_EXISTED);
        }

        if (userRepository.existsByPhoneNumber(phone)) {
            throw new AppException(ErrorCode.USER_EXISTED);
        }

        if (userCreationRequest.getRole() == RoleCode.DRIVER) {
            if (userCreationRequest.getLicenseNumber() == null || userCreationRequest.getLicenseNumber().isBlank()) {
                throw new AppException(ErrorCode.DRIVER_LICENSE_REQUIRED);
            }

            String licenseNumber = normalizeLicenseNumber(userCreationRequest.getLicenseNumber());
            if (driverRepository.existsByLicenseNumber(licenseNumber)) {
                throw new AppException(ErrorCode.DRIVER_LICENSE_EXISTED);
            }
        }
    }

    private Role getRegistratiionRole(RoleCode role) {
        return roleRepository.findByRole(role.name()).orElseThrow(
                () -> new AppException(ErrorCode.ROLE_NOT_EXISTED)
        );
    }

    private User createUser(UserCreationRequest userCreationRequest, Role role) {
        User user = new User();

        user.setUsername(normalizeUsername(userCreationRequest.getUsername()));
        user.setEmail(normalizeEmail(userCreationRequest.getEmail()));
        user.setPhoneNumber(normalizePhone(userCreationRequest.getPhoneNumber()));
        user.setPassword(passwordEncoder.encode(userCreationRequest.getPassword()));
        user.setRole(role);
        user.setActive(true);
        return userRepository.save(user);
    }


    private void createDriverProfile(User user, UserCreationRequest userCreationRequest) {
        Driver driver = new Driver();
        driver.setUser(user);
        driver.setFirstName(userCreationRequest.getFirstName().trim());
        driver.setLastName(userCreationRequest.getLastName().trim());
        driver.setPhoneNumber(userCreationRequest.getPhoneNumber());
        driver.setLicenseNumber(normalizeLicenseNumber(userCreationRequest.getLicenseNumber()));
        driverRepository.save(driver);
    }

    private void createCustomerProfile(User user, UserCreationRequest userCreationRequest) {
        Customer customer = new Customer();
        customer.setUser(user);
        customer.setFirstName(userCreationRequest.getFirstName().trim());
        customer.setLastName(userCreationRequest.getLastName().trim());
        customer.setPhoneNumber(userCreationRequest.getPhoneNumber());
        customerRepository.save(customer);
    }


    private String normalizePhone(String value) {

        return value.trim();
    }

    private String normalizeUsername(String value) {
        return value.trim().toLowerCase(Locale.ROOT);
    }


    private String normalizeEmail(String value) {
        return value.trim().toLowerCase(Locale.ROOT);
    }

    private String normalizeLicenseNumber(String value) {
        return value.trim().toUpperCase(Locale.ROOT);
    }

    @Transactional
    public UserResponse updateUser(UserUpdateRequest userUpdateRequest, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        userMapper.updateUser(userUpdateRequest, user);
        if (userUpdateRequest.getPassword() != null && !userUpdateRequest.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userUpdateRequest.getPassword()));
        }

        return userMapper.toUserResponse(userRepository.save(user));
    }

    public List<UserResponse> getAllUsers() {
        return userMapper.toUserResponseList((List<User>) userRepository.findAll());
    }

    public UserResponse getUserById(Long id) {
        return userMapper.toUserResponse(userRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED)));
    }
}
