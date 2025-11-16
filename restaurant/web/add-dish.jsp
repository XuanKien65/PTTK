<%@taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Dishes</title>
    
    <style>
    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
    }

    body {
        font-family: Arial, sans-serif;
        background-color: #000;
        color: #fff;
        min-height: 100vh;
        padding: 20px;
    }

    .main-container {
        max-width: 1200px;
        margin: 0 auto;
        background-color: #111;
        padding: 20px;
        border-radius: 10px;
    }

    h1 {
        text-align: center;
        margin-bottom: 10px;
        font-size: 36px;
    }

    .subtitle {
        text-align: center;
        margin-bottom: 30px;
        color: #ccc;
    }

    .alert {
        padding: 15px;
        margin-bottom: 20px;
        border-radius: 5px;
    }

    .alert-success {
        background-color: #222;
        color: #0f0;
    }

    .alert-error {
        background-color: #222;
        color: #f00;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-bottom: 20px;
    }

    th, td {
        padding: 12px;
        text-align: left;
        border: 1px solid #555;
    }

    th {
        background-color: #222;
    }

    td {
        background-color: #111;
    }

    .button-container {
        display: flex;
        justify-content: center;
        gap: 10px;
    }

    a.back-btn,
    button.open-modal-btn {
        padding: 10px 20px;
        background-color: #222;
        color: #fff;
        border: 1px solid #555;
        border-radius: 5px;
        cursor: pointer;
        text-decoration: none;
    }

    .modal-overlay {
        position: fixed;
        top: 0; left: 0;
        width: 100%; height: 100%;
        background-color: rgba(0,0,0,0.9);
        display: none;
        z-index: 999;
    }

    .modal-content {
        position: fixed;
        top: 50%; left: 50%;
        transform: translate(-50%, -50%);
        background-color: #111;
        color: #fff;
        padding: 20px;
        border-radius: 10px;
        display: none;
        z-index: 1000;
    }

    .close-modal {
        position: absolute;
        top: 10px; right: 10px;
        cursor: pointer;
        font-size: 24px;
    }

    .modal-overlay.show,
    .modal-content.show {
        display: block;
    }

    input, textarea {
        width: 100%;
        padding: 10px;
        margin-bottom: 15px;
        background-color: #111;
        color: #fff;
        border: 1px solid #555;
        border-radius: 5px;
    }

    button.add-dish-btn {
        width: 100%;
        padding: 10px;
        background-color: #222;
        color: #fff;
        border: 1px solid #555;
        border-radius: 5px;
        cursor: pointer;
    }
</style>
</head>
<body>
    <div class="main-container">
        <h1>Manage Dishes</h1>
        <p class="subtitle">Create, view, and organize your restaurant menu</p>

        <c:if test="${not empty requestScope.successMessage}">
            <div class="alert alert-success">
                ${requestScope.successMessage}
            </div>
        </c:if>
        
        <c:if test="${not empty requestScope.errorMessage}">
            <div class="alert alert-error">
                ${requestScope.errorMessage}
            </div>
        </c:if>

        <div class="dish-table-section">
            <h2>Dish List</h2>
            
            <c:choose>
                <c:when test="${not empty dishList}">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Price ($)</th>
                                <th>Description</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="dish" items="${dishList}">
                                <tr>
                                    <td>${dish.id}</td>
                                    <td>${dish.name}</td>
                                    <td>${dish.price}</td>
                                    <td>${dish.description}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:when>
                <c:otherwise>
                    <p>No dishes found in the database.</p>
                </c:otherwise>
            </c:choose>
        </div>

        <div class="button-container">
            <a class="back-btn"><span>Back</span></a>
            <button class="open-modal-btn" id="openModalBtn">Add New Dish</button>
        </div>
        
    </div>

    <div class="modal-overlay" id="modalOverlay"></div>
    
    <div class="modal-content" id="modalContent">
        <span class="close-modal" id="closeModalBtn">&times;</span>
        
        <jsp:include page="addDishFrm.jsp" />
        
    </div>

    <script>
        const openModalBtn = document.getElementById('openModalBtn');
        const closeModalBtn = document.getElementById('closeModalBtn');
        const modalOverlay = document.getElementById('modalOverlay');
        const modalContent = document.getElementById('modalContent');

        function openModal() {
            modalOverlay.classList.add('show');
            modalContent.classList.add('show');
        }

        function closeModal() {
            modalOverlay.classList.remove('show');
            modalContent.classList.remove('show');
        }

        openModalBtn.addEventListener('click', openModal);
        closeModalBtn.addEventListener('click', closeModal);
        modalOverlay.addEventListener('click', closeModal); 
        
    </script>
</body>
</html>