package SE347.EasyTravel.service;

import SE347.EasyTravel.dao.UserRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import SE347.EasyTravel.entity.User;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService implements UserInterfaceService{

    private UserRepo userRepo;
//    private S3Service s3Service;
//    private BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
//        this.s3Service = s3Service;
//        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User findByUsername(String username){
        return this.userRepo.findByUsername(username);
    }

    @Override
    public User findByEmail(String email) {
        return this.userRepo.findByEmail(email);
    }

    @Override
    public Page<User> findByRole(String role, Pageable pageable) {
        return this.userRepo.findByRole(role, pageable);
    }

    @Override
    public Page<User> findByStatus(String status, Pageable pageable) {
        return this.userRepo.findByStatus(status, pageable);
    }

    @Override
    public Page<User> findByRoleAndStatus(String role, String status, Pageable pageable) {
        return this.userRepo.findByRoleAndStatus(role, status, pageable);
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = this.userRepo.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("Account is not found!");
        }

        String authority = user.getRole();

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority(authority))
        );
    }

}
