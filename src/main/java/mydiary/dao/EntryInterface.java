package mydiary.dao;

import java.util.List;

import mydiary.entities.Entry;

public interface EntryInterface {
		public void save(Entry entry);
		public void update(Entry entry);
		public void delete(Entry entry);
		public Entry findById(int id);
		public List<Entry> findAll();
        public List<Entry>findByUserid(int id);
	}

