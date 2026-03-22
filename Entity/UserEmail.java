package PACKAGE_NAME.Entity;

public class UserEmail {
    @Entity

    @Table(name = "user_emails")

    @Getter

    @Setter

    public class UserEmail {

        no usages

        @Id

        @GeneratedValue(strategy GenerationType-1DENTITY)

        private Long id;



        no usages


        private String email,



        no usages


        private Boolean isPrimary;



        no usages


        private LocalDateTime verifiedAt;



        no usages


        @Nany Toona



        @JoinColumn(name = "user id", nullable = false)



        private User user;



    }
}
