let usersData = [];

async function loadUsers() {
    const response = await fetch("/api/admin/users")
    const users = await response.json()
    usersData = users;
    const tbody = document.getElementById("usersTableBody");
    tbody.innerHTML = "";

    users.forEach(user => {
        const row = `
            <tr>
                <td>${user.id}</td>
                <td>${user.name}</td>
                <td>${user.surname}</td>
                <td>${user.age}</td>
                <td>${user.email}</td>
                <td>${user.roles.join(" ")}</td>
                <td><button class="btn btn-info"onclick="openEditModal(${user.id})"> Edit</button></td>
                <td><button class="btn btn-danger" onclick="openDeleteModal(${user.id})">Delete</button></td>
            </tr>
        `;
        tbody.innerHTML += row;
    });
}

loadUsers();

document.getElementById("confirmDeleteBtn").addEventListener("click", async () => {
    const id = document.getElementById("deleteUserId").value;

    await fetch(`/api/admin/users/${id}`, {
        method: "DELETE",
        credentials: "same-origin",
        headers: {
            "X-XSRF-TOKEN": getCsrfToken()
        }
    });

    $(`#deleteModal`).modal(`hide`);
    loadUsers();
});

function getCsrfToken() {
    return document.cookie
        .split("; ")
        .find(row => row.startsWith("XSRF-TOKEN="))
        .split("=")[1];
}

function openDeleteModal(id) {
    const user = usersData.find(u => u.id === id);
    document.getElementById("deleteUserId").value = user.id
    document.getElementById("deleteUserName").value = user.name
    document.getElementById("deleteUserSurname").value = user.surname
    document.getElementById("deleteUserAge").value = user.age
    document.getElementById("deleteUserEmail").value = user.email
    document.getElementById("deleteUserRoles").value = user.roles.join(" ")

    $("#deleteModal").modal("show");
}

document.getElementById("addUserBtn").addEventListener("click", async () => {
    const rolesSelect = document.getElementById("newUserRoles");
    const rolesId = Array.from(rolesSelect.selectedOptions).map(option => Number(option.value));

    const newUser = {
        name: document.getElementById("newUserName").value,
        surname: document.getElementById("newUserSurname").value,
        age: document.getElementById("newUserAge").value,
        email: document.getElementById("newUserEmail").value,
        password: document.getElementById("newUserPassword").value,
        rolesId: rolesId
    };

    await fetch(`/api/admin/users/`, {
        method: "POST",
        credentials: "same-origin",
        headers: {
            "Content-Type": "application/json",
            "X-XSRF-TOKEN": getCsrfToken()
        },
        body: JSON.stringify(newUser)
    });
    document.getElementById("addUserForm").reset();
    loadUsers();
    $('.nav-tabs a[href="#usersTable"]').tab('show');
});

document.getElementById("confirmEditBtn").addEventListener("click", async () => {
    const id = document.getElementById("editUserId").value;
    const rolesSelect = document.getElementById("editUserRoles");
    const rolesId = Array.from(rolesSelect.selectedOptions).map(option => Number(option.value));

    const newUser = {
        id: Number(id),
        name: document.getElementById("editUserName").value,
        surname: document.getElementById("editUserSurname").value,
        age: document.getElementById("editUserAge").value,
        email: document.getElementById("editUserEmail").value,
        password: document.getElementById("editUserPassword").value,
        rolesId: rolesId
    };

    await fetch(`/api/admin/users/${id}`, {
        method: "PUT",
        credentials: "same-origin",
        headers: {
            "Content-Type": "application/json",
            "X-XSRF-TOKEN": getCsrfToken()
        },
        body: JSON.stringify(newUser)
    });
    $(`#editModal`).modal(`hide`);
    loadUsers();

});

function openEditModal(id) {
    const user = usersData.find(u => u.id === id);
    document.getElementById("editUserId").value = user.id
    document.getElementById("editUserName").value = user.name
    document.getElementById("editUserSurname").value = user.surname
    document.getElementById("editUserAge").value = user.age
    document.getElementById("editUserEmail").value = user.email
    document.getElementById("editUserPassword").value = ""

    $("#editModal").modal("show");
}



