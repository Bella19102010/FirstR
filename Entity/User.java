package PACKAGE_NAME.Entity;

public class User {
    @Entity



    @Table(name = "users")



    @Getter



    Setter

    public class User {



        no usages

        @Id

        @GeneratedValue(strategy GenerationType IDENTITY)

        private Long id;



        no usages



        @oneTone (mappedBy = "user")



        private UserCredentials credentials;



        no usages



        @One Tone (mappedBy = "user")


        private UserPersonalData personalData;


        no usages

        @OneToOne (mappedBy = "user")



        private UserStatus status;


    }
