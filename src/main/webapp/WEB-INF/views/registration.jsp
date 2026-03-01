<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="<c:url value="/resources/styles/style.css"/>">
</head>
<body>

<div class="header">
  <div class="first">
   <img src="<c:url value="/resources/images/diary.jpg"/>" width="60" height="60">
  </div>
  <div class="second">
     My Diary App
  </div>
  
</div>
<br/><br/>
<hr/>
<div class="main">
<div class="body-image">
<img src="<c:url value="/resources/images/diary.jpg"/>" width="200px" height="200px">
</div>
<div class="body-text">
  <h1>Registration Page</h1><br/><br/>
  <form action="./saveuser">
 <label>UserName</label><input type="text" name="uname"placeholder="Enter your name here"><br/><br/>
  <label>Password </label><input type="password" name="password" placeholder="Enter your password here"><br/><br/>
   <button type="submit" class="button">Register</button>
  </form><br/><br/>
  Existing user? <a href="./home">Login</a> here
</div>
</div>
</body>
</html>