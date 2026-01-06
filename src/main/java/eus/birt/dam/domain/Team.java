package eus.birt.dam.domain;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.fasterxml.jackson.annotation.JsonManagedReference;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="teams")
public class Team implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	
	private String city;
	
	private String nationality;
	
	@Column(name="team_Principal")
	private String teamPrincipal;
	
	@Column(name="num_races")
	private Integer numRaces;
	
	@Column(name="num_wins")
	private Integer numWins;
	
	@Column(name="num_podiums")
	private Integer numPodiums;
	
	@JsonManagedReference
	@OneToMany (mappedBy = "team",cascade = CascadeType.ALL)
	List <Driver> drivers = new ArrayList<>();

	public Team(String name, String city, String nationality, String teamPrincipal,Integer numRaces, Integer numWins, Integer numPodiums) {
		super();
		this.name = name;
		this.city = city;
		this.nationality = nationality;
		this.teamPrincipal = teamPrincipal;
		this.numPodiums = numPodiums;
		this.numRaces = numRaces;
		this.numWins = numWins;
	}
	
}
