package idusw.springboot.jpa202112053.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "b_202112053")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@ToString
public class BoardEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bno;
    private String title;
    private String content;
    private Long views;
    private String block;

    @ManyToOne
    private MemberEntity writer;
}
