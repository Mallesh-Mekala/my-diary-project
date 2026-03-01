package mydiary.entities;

import java.time.LocalDate;

import javax.persistence.Entity;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name="entries")
public class Entry {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator="entry_seq_gen")
	@SequenceGenerator(name="entry_seq_gen", sequenceName="entries_seq", allocationSize=1)
	private int id;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate entrydate;
	private String description;	
	private int userid;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public LocalDate getEntrydate() {
		return entrydate;
	}
	public void setEntrydate(LocalDate entrydate) {
		this.entrydate = entrydate;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	
}
