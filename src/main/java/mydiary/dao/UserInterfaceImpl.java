package mydiary.dao;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import mydiary.entities.User;
@Component
public class UserInterfaceImpl implements UserInterface {
	@Autowired
	private HibernateTemplate hibernateTemplate;
	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}
   @Transactional(readOnly=false)
	public void save(User user) {
	       hibernateTemplate.save(user);
		}
   @Transactional(readOnly=false)
	public void update(User user) {
		hibernateTemplate.update(user);

	}
   @Transactional(readOnly=false)

	public void delete(User user) {
		hibernateTemplate.delete(user);

	}
   @Transactional(readOnly=false)
	public User findById(int id) {
		return hibernateTemplate.get(User.class,id);

	}
    
	public List<User> findAll() {
		return hibernateTemplate.loadAll(User.class);

	}

	public User findByUsername(String username) {

	    DetachedCriteria criteria = DetachedCriteria.forClass(User.class);
	    criteria.add(Restrictions.eq("uname", username));

	    List<User> users = (List<User>) hibernateTemplate.findByCriteria(criteria);

	    if (users != null && users.size() > 0) {
	        return users.get(0);   // ✅ return first user
	    }

	    return null;   // if no user found
	}

}
