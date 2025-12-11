package in.baalaji.authify.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;

//Mark this as a JPA Entity
@Entity
@Table(name = "tbl_users")
@Data      //This will automatically create Getter & Setter etc
@AllArgsConstructor //Creates a constructor with all fields.
@NoArgsConstructor //Creates a constructor with no arguments.
@Builder
public class UserEntity {


//    @Id → Primary key
//    @GeneratedValue → Auto-increment
//    IDENTITY → MySQL’s auto-increment strategy

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String userId;
    private String name;
    @Column(unique = true)
    private String email;
    private String password;
    private String verifyOtp;
    private Boolean isAccountVerified;
    private Long verifyOtpExpireAt;
    private String resetOtp;
    private Long resetOtpExpireAt;


    @CreationTimestamp
    @Column(updatable = false)
    private Timestamp createdAt;
    @UpdateTimestamp
    private Timestamp updatedAt;

}
