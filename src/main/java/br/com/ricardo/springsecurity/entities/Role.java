package br.com.ricardo.springsecurity.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "tb_roles")
public class Role {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "role_id")
	private Long roleId;
	private String name;


	public enum Values {
		BASIC(2L),
		ADMIN(1L);

		Long roleId;

		Values(Long roleId) {
			this.roleId = roleId;
		}



	}
}
