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
Welcome  ${user.uname}
 
<div class="main">
<div class="body-image">
<img src="<c:url value="/resources/images/diary.jpg"/>" width="200px" height="200px">
</div>
<div class="body-text">
  <h1>UPDATE ENTRY</h1><br/><br/>
  <form action="./processentryupdate" method="post">
 <label>Date</label><input type="date" name="entrydate" value="${entry.entrydate}"readonly><br/><br/>
  <label>Description </label>
  <textarea rows="10" cols="30" name="description">  ${entry.description}</textarea>
  <input type="hidden" name="userid" value="${user.id}">
  <input type="hidden" name="id" value="${entry.id }">
  
  <br/><br/>
  <button type="submit" class="button">Update Entry</button>
  </form><br/><br/> 
</div>
</div>
</body>
</html>