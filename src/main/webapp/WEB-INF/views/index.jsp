<%--
  Created by IntelliJ IDEA.
  User: RoastedBear
  Date: 2025-07-16
  Time: 오전 11:39
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>
    <h2>나의 boot화면</h2>

<script>
    const server = new WebSocket("ws://localhost:9999/chatting");
    server.onopen=(data)=>{
        console.log(data);
    }
    server.onmessage=(data)=>{
        console.log(data)
    }
</script>
</body>
</html>
