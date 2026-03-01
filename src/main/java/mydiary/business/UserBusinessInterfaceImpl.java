package mydiary.business;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mydiary.dao.UserInterface;
import mydiary.entities.User;
@Component
public class UserBusinessInterfaceImpl implements UserBusinessInterface {
	@Autowired
	private UserInterface userInterface;

	public UserInterface getUserInteface() {
		return userInterface;
	}

	public void setUserInteface(UserInterface userInteface) {
		this.userInterface = userInteface;
	}

	public void save(User user) {
		userInterface.save(user);
		
	}

	public void update(User user) {
		userInterface.update(user);
		
	}

	public void delete(User user) {
		userInterface.delete(user);
		
	}

	public User findById(int id) {
		return userInterface.findById(id);
	}

	public List<User> findAll() {
		return userInterface.findAll();
	}

	public User findByUsername(String username) {
		return userInterface.findByUsername(username);
	}

	
	

}
