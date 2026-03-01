package mydiary.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mydiary.dao.EntryInterface;
import mydiary.entities.Entry;
@Component
public class EntryBusinessInterfaceImpl implements EntryBusinessInterface {
	@Autowired
	private EntryInterface entryInterface;

	public void save(Entry entry) {
		entryInterface.save(entry);
		
	}

	public void update(Entry entry) {
		entryInterface.update(entry);
	}

	public void delete(Entry entry) {
		entryInterface.delete(entry);
	}

	public Entry findById(int id) {
		return entryInterface.findById(id);
	}

	public List<Entry> findAll() {
		return entryInterface.findAll();
	}

	public List<Entry> findByUserid(int id) {
		return entryInterface.findByUserid(id);
	}

	
}
