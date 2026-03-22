package PACKAGE_NAME.Entity;

public class UserStasus {
    @Entity

    @Table (name="user_status")

    @Getter

    @Setter

    public class UserStatus (

            @Id

            private Long userId/

                    @0neToOne

                    @Mapald

                    @JoinColumn (name "user_id")

    private User user/

    private Boolean enabled/

    private LocalDateTime createdAt/

    private LocalDateTime deletedAt/}
}
