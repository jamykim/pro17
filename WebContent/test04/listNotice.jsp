<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.*,sec03.ex01.*"
    isELIgnored="false"%>
    
<%@ taglib prefix= "fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix= "c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>공지사항</title>

   <style>
    .cls1{
     font -size :40px; 
     text-align :center;
      }
    .cls2 {
     font- size : 20px;
     text-align :center;
      }
    </style>
</head>
<body>
<p class ="cls1">공지사항</p>

<table align ="center" border="1">
 <tr align = "center" bgcolor= "lightgreen">
    <td width=7%><b>번호</b></td>
    <td width=7%><b>제목</b></td>
    <td width=7%><b>게시일</b></td>
    
 </tr>
 
 
  <c:choose>
     <c:when test="${empty noticesList }">
      <tr>
       <td colspan=5>
        <b>등록된 회원이 없습니다 </b>
       </td>
     </tr>
    </c:when>
    <c:when test ="${!empty noticesList}">
     <c:forEach var ="mem" items="${noticesList }">
        <tr align="center">
          <td>${mem.num }</td>
          <td>${mem.title}</td>
          <td>${mem.postedDate }</td>
         </tr>
     </c:forEach>
   </c:when>
  </c:choose>
</table>

<a href="#">
<p class= "cls2">회원가입하기</p>
</a>


</body>
</html> 