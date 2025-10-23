some observations:

AUTHENTICATION:

    1) Authentication is easy and can be done using 2 simple steps
        i) create custom UserDetailsService class 
        ii) create DaoAuthenticationProvider bean
    2) These will AUTOMATICALLY take care of your entire authentication mechanism 
        by
        i)comparing provided user details with user details in db or inmemory
        ii)storing authenticated user in securityContextHolder if authenticated.
    3) SecurityContextHolder will store authenticated user details till session is completed for STATEFUL backend service
        (formLogin(Customizer.withDefaults(),httpBasic(Customizer.withDefaults())

    4⭐) .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS) for stateless things might get a little more complicated.
    5) we need to create a custom JWT filter to MANUALLY extract,validate token and then MANUALLY call our customUserDetailsService class to authenticate user and 
        then MANUALLY store it in SecurityContextHolder.



AUTHORIZATION:

    1) It is simple. can be done in 2 ways.
        i) in securityConfig , in securityFilterChain method using hasRole() method for API level authorization
        ii) by using method level @PreAuthorize() for more fine grained method level authorization.

    2) If you want you can just use @PreAuthorize() and ignore filter chain.