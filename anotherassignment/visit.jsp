<html>
<body>

<h2>Page Visit Counter</h2>

<%
    Integer count = (Integer) session.getAttribute("count");

    if (count == null) {
        count = 1;
    } else {
        count = count + 1;
    }

    session.setAttribute("count", count);
%>

<h3>Number of visits: <%= count %></h3>

</body>
</html>