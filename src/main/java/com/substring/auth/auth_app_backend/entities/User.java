package com.substring.auth.auth_app_backend.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Instant;
import java.util.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_id")
    private UUID id;
    @Column(name="user_email" ,unique=true, length=300)
    private String email;
    @Column(name="user_name", length = 100)
    private String name;
    private String password;
    private String image;
    private boolean enable=true;
    private Instant createAt=Instant.now();
    private Instant updateAT=Instant.now();

    @Enumerated(EnumType.STRING)
    private Provider provider = Provider.LOCAL;

    @ManyToMany(fetch=FetchType.EAGER)
    @JoinTable(name="user_roles",
            joinColumns = @JoinColumn(name="user_id"),
            inverseJoinColumns = @JoinColumn(name="role_id"))
    private Set<Role> roles= new HashSet<>();

    @PrePersist
    protected void onCreate(){
        Instant now = Instant.now();
        if (createAt==null) {
            createAt = now;
            updateAT = now;
        }
    }

    @PreUpdate
    protected void onUpdate(){

        updateAT = Instant.now();
        if (updateAT==null) {updateAT = Instant.now();
        }
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

       List<SimpleGrantedAuthority> list= roles
               .stream()
               .map(role->new SimpleGrantedAuthority(role.getName()))
               .toList();

        return List.of();
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.enable;
    }
}
