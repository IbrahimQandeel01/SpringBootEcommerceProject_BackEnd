package com.ecommerce.Ecommerce_Project.security.services;

import com.ecommerce.Ecommerce_Project.model.User;
import com.ecommerce.Ecommerce_Project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    UserRepository userRepository;

    @Override
    // why here we use @Transactional?
    // Answer: The @Transactional annotation is used here to
    // ensure that the database operations
    // performed within this method are executed within a transaction context.
    // This is important for maintaining data integrity and consistency,
    // especially when loading user details that may involve multiple database queries or operations.
    // If any part of the operation fails,
    // the transaction can be rolled back to prevent partial updates or inconsistent states.
    // but this method only reads data from database, so why we need transaction here?
    // Answer: While this method primarily reads data from the database,
    // using @Transactional can still be beneficial.
    // It ensures that the read operation is consistent and isolated from other concurrent transactions.
    // Additionally, if the User entity has lazy-loaded associations,
    // the transaction will keep the session open, allowing those associations to be fetched if needed.
    // Therefore, using @Transactional here helps maintain data integrity and ensures proper handling of any potential lazy loading.

    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found with username: " + username));

        return UserDetailsImpl.build(user);
    }


}