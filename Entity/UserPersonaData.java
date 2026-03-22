@Entity

@Table (name = "user_personal_data")

@Getter

Setter

public class UserPersonalData (

        eld

private Long userId:

        @OneToOne

        @MapsId

        @JoinColumn(name = "user_id")

private User user:

private String firstName:

private String lastName:

private LocalDate birthrate: