package PACKAGE_NAME.Entity;

public class UserCREd {
    package PACKAGE_NAME.Entity;

    public class UserPersonaData {

        @Entity



        @Table(name="user_credentials")



        @Getter


        @Setter



        public class UserCredentials {



            no usages


            @Id



            private Long userId;

            no usages

            @OneToOne

            @Maps

            @JoinColumn(name = "user_id")

            private User user;

            no usages

            @Column(unique = true, nullable = false)

            private String username;

            no usages

            @Column(name = "password_hash", nullable = false)

            private String passwordHash;

        }
}
