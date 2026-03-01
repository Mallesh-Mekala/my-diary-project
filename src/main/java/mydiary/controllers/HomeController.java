package mydiary.controllers;


import java.util.List;

import javax.servlet.http.HttpSession;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import mydiary.business.EntryBusinessInterface;
import mydiary.business.UserBusinessInterface;
import mydiary.entities.Entry;
import mydiary.entities.User;

@Controller
public class HomeController {
	@Autowired
	private UserBusinessInterface userBusinessInterface ;
	@Autowired
	HttpSession session;
	
	public UserBusinessInterface getUserBusinessInterface() {
		return userBusinessInterface;
	}

	public void setUserBusinessInterface(UserBusinessInterface userBusinessInterface) {
		this.userBusinessInterface = userBusinessInterface;
	}
	@Autowired
	private EntryBusinessInterface entryBusinessInterface;

	public EntryBusinessInterface getEntryBusinessInterface() {
		return entryBusinessInterface;
	}

	public void setEntryBusinessInterface(EntryBusinessInterface entryBusinessInterface) {
		this.entryBusinessInterface = entryBusinessInterface;
	}

	@RequestMapping("home")
	public ModelAndView homepage() {
		ModelAndView model = new ModelAndView("login");
		return model;

	}

	@RequestMapping("register")
	public ModelAndView registraion() {
		ModelAndView model = new ModelAndView("registration");
		return model;

	}

	@RequestMapping("saveuser")
	public ModelAndView saveuser(@ModelAttribute("user")User user) {
		ModelAndView model = new ModelAndView("registrationsuccess");
		userBusinessInterface.save(user);
		return model;

	}
	@RequestMapping("authenticate")
	public ModelAndView authenticate(@ModelAttribute("user") User user)
	{
	    ModelAndView model = new ModelAndView("login");

	    User user1 = userBusinessInterface.findByUsername(user.getUname());

	    if(user1 != null && user.getPassword().equals(user1.getPassword()))
	    {
	        session.setAttribute("user", user1);

	        List<Entry> entries = entryBusinessInterface.findByUserid(user1.getId());

	        model.setViewName("loginsuccess");
	        model.addObject("user", user1);
	        model.addObject("entrieslist", entries);
	    }

	    return model;
	}
    @RequestMapping("addentry")
    public ModelAndView addentry()
    {
    	ModelAndView model=new ModelAndView("addentryform");
    	return model;
    }
    @RequestMapping("saveentry")
    public ModelAndView saveentry(@ModelAttribute("entry") Entry entry)
    {
        User user1 = (User) session.getAttribute("user");

        // ✅ SET USERID BEFORE SAVING
        entry.setUserid(user1.getId());

        entryBusinessInterface.save(entry);

        List<Entry> entries = entryBusinessInterface.findByUserid(user1.getId());

        ModelAndView model = new ModelAndView("loginsuccess");
        model.addObject("entrieslist", entries);
        model.addObject("user", user1);

        return model;
    }
   @RequestMapping("viewentry")
    public ModelAndView viewentry(@RequestParam("id") int id)
    {
	   ModelAndView model=new ModelAndView("displayentry");
	  Entry entry= entryBusinessInterface.findById(id);
	   model.addObject("entry", entry);
		return model;
    	
    }
   @RequestMapping("loginsuccess")
   public ModelAndView loginsuccess()
   {
	    ModelAndView model=new ModelAndView("loginsuccess");
	    User user1=(User)session.getAttribute("user");
	    List<Entry>entries=null;
		try {
			entries=entryBusinessInterface.findByUserid(user1.getId());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		model.addObject("entrieslist", entries);
	   
		return model;
   	
   }
   @RequestMapping("updateentry")
   public ModelAndView updateentry(@RequestParam("id") int id)
   {
	   ModelAndView model=new ModelAndView("displayupdateentry");
	   Entry entry= entryBusinessInterface.findById(id);
	   model.addObject("entry", entry);
	   User user1=(User)session.getAttribute("user");
	   if(user1==null)
		   model.setViewName("login");
		return model;
   	
   }
   @RequestMapping("processentryupdate")
   public ModelAndView processentryupdate(@ModelAttribute("entry") Entry entry)
   {
       User user1 = (User) session.getAttribute("user");

       // ✅ SET USERID BEFORE SAVING
       entry.setUserid(user1.getId());

       entryBusinessInterface.update(entry);

       List<Entry> entries = entryBusinessInterface.findByUserid(user1.getId());

       ModelAndView model = new ModelAndView("loginsuccess");
       model.addObject("entrieslist", entries);
       model.addObject("user", user1);

       return model;
   }
   @RequestMapping("deleteentry")
   public ModelAndView deleteentry(@RequestParam("id") int id) {

       User user1 = (User) session.getAttribute("user");

       if(user1 == null)
           return new ModelAndView("login");

       Entry entry = entryBusinessInterface.findById(id);

       if (entry != null) {
           entryBusinessInterface.delete(entry);
       }

       List<Entry> entries = entryBusinessInterface.findByUserid(user1.getId());

       ModelAndView model = new ModelAndView("loginsuccess");
       model.addObject("entrieslist", entries);

       return model;
   } 
   @RequestMapping("signout")
   public String signout(HttpSession session) {
       session.invalidate();
       return "redirect:/home";
   }
   
}
