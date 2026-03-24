<html>
<body>

<h2>JSP Implicit Objects Demo</h2>

<h3>Request Object</h3>
Method: <%= request.getMethod() %><br>

<h3>Response Object</h3>
Content Type: <%= response.getContentType() %><br>

<h3>Session Object</h3>
Session ID: <%= session.getId() %><br>

<h3>Application Object</h3>
Server Info: <%= application.getServerInfo() %><br>

</body>
</html>