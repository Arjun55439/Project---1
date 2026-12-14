\<!DOCTYPE html>

\<html> \<head>     \<title>Student Management App\</title>

```
<style>
    body {
        font-family: Arial;
        background-color: #f2f2f2;
        text-align: center;
        padding: 30px;
    }

    .container {
        background: white;
        padding: 25px;
        width: 350px;
        margin: auto;
        border-radius: 10px;
        box-shadow: 0 0 10px gray;
    }

    input {
        width: 90%;
        padding: 10px;
        margin: 10px;
    }

    button {
        padding: 10px 20px;
        background: blue;
        color: white;
        border: none;
        cursor: pointer;
        border-radius: 5px;
    }

    li {
        padding: 10px;
        list-style: none;
        background: #eee;
        margin: 8px;
    }

    .delete {
        background: red;
        margin-left: 10px;
    }
</style>
```

\</head>

\<body>

\<div class="container">

```
<h2>Student Management App</h2>

<input type="text" id="studentName"
       placeholder="Enter Student Name">

<input type="number" id="studentAge"
       placeholder="Enter Student Age">

<button onclick="addStudent()">Add Student</button>

<h3>Student List</h3>

<ul id="studentList"></ul>
```

\</div>

\<script>  function addStudent() {      let name = document.getElementById("studentName").value;     let age = document.getElementById("studentAge").value;      if (name === "" || age === "") {         alert("Please enter all details!");         return;     }      let list = document.getElementById("studentList");      let li = document.createElement("li");      li.textContent = name + " - Age: " + age;      let deleteButton = document.createElement("button");      deleteButton.textContent = "Delete";     deleteButton.className = "delete";      deleteButton.onclick = function() {         li.remove();     };      li.appendChild(deleteButton);      list.appendChild(li);      document.getElementById("studentName").value = "";     document.getElementById("studentAge").value = "";  }  \</script>

\</body> \</html>

