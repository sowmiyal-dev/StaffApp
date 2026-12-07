<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Staff Login</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.9/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-yEPZ7jP9S0QKiUQ0m3jjsO4ProIW7wvR9gXkI7JOGa2XVsw53Yke2bsdkBbjmmiX" crossorigin="anonymous">
</head>
<body>
<form class="container border border-primary p-3 mt-5 rounded-2" style="width:300px" method="post" action="StaffLogin">
<p class="h4 text-center">Staff Login</p>

<input class="form-control mt-2" type="text" placeholder="Enter staff id" name="id" required>

<input class="form-control mt-2" type="password" placeholder="Enter password" name="password" required>

<button class="btn btn-primary text-white w-100 mt-2" type="submit">Login</button>
<p class="text-center mt-2">Do not have an account? <a href="StaffRegister.jsp" class="btn btn-warning">Sign up</a></p>
</form>
</body>
</html>