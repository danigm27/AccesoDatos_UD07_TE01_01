package eus.birt.dam.domain;

import java.io.Serializable;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name="drivers")
public class Driver implements Serializable{
	
	private static final long serialVersionUID = 1L;
		
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="first_name")
	private String firstName;
	
	@Column(name="last_name")
	private String lastName;
	
	@Column(name="num_races")
	private Integer numRaces;
	
	@Column(name="num_wins")
	private Integer numWins;
	
	@Column(name="num_podiums")
	private Integer numPodiums;
		
	@DateTimeFormat (pattern = "yyyy-MM-dd")
	private LocalDate birthDate;
	
	private String nationality;
	
	@JsonBackReference
	@ManyToOne
	@JoinColumn (name = "team_id")
	private Team team;
	
	//Añade propiedad teamName a JSON 
	@JsonProperty("teamName")
	public String getTeamName() {
	    return team != null ? team.getName() : null;
	}
	
	public Driver(String firstName, String lastName, LocalDate birthDate, String nationality, Integer numRaces, Integer numWins, Integer numPodiums) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.birthDate = birthDate;
		this.nationality = nationality;
		this.numPodiums = numPodiums;
		this.numRaces = numRaces;
		this.numWins = numWins;
	}	
		

}
