<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@ taglib uri="http://www.springframework.org/tags/form" prefix="sf"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login</title>
</head>
<body>

	<%@ include file="Header.jsp"%>

	<sf:form method="post" modelAttribute="form">

		<div align="center">

			<h1 style="color: navy">Login</h1>

			<h3 style="color: red">${msg}</h3>

			<table>

				<tr>
					<th align="left">Login ID :</th>

					<td><sf:input path="login" placeholder="enter your login" />
					</td>

					<td><sf:errors path="login" cssStyle="color:red" /></td>
				</tr>

				<tr>
					<th align="left">Password :</th>

					<td><sf:password path="password"
							placeholder="enter your password" /></td>

					<td><sf:errors path="password" cssStyle="color:red" /></td>
				</tr>

				<tr>
					<th></th>

					<td><input type="submit" name="operation" value="signIn">
						<input type="submit" name="operation" value="reset"></td>
				</tr>

			</table>
		</div>

	</sf:form>

</body>
</html>