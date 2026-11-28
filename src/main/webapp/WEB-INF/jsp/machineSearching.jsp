<%@page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Manage hospitals panel</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>

<!--This script is used for checkboxes logic. At least one checkbox should be chosen-->
<script>

</script>
<body>
<div class="container">

    <!-- CRITERIA INPUT SECTION -->
    <!-- Submit button automatically sends get request with specified parameters -->
    <form>
        <!-- this input TEXT is bound with name parameter. SearchCriteria -->
        <label for="machineNameId">Machine name</label>
        <input name="machineName" type="text" id="machineNameId"/>
        <!-- this input CHECKBOX is bound with machineType parameter. SearchCriteria -->
<!--        <c:forEach items="${availableMachineTypes}" var="machineType" varStatus="status">-->
<!--            <div class="form-check">-->
<!--                <input class="form-check-input" type="checkbox" value="test" id="${machineType}">-->
<!--            </div>-->
<!--        </c:forEach>-->
        <!-- this input HIDDEN is bound with page parameter. It is always 0 because we start for new Page SearchCriteria -->

        <!-- this input HIDDEN is bound with pageSize parameter. SearchCriteria -->

        <!-- SUBMIT BUTTON -->
    </form>

    <!-- DISPLAY CONTENT SECTION -->
<!--    <div class="list-group">-->
<!--        <c:forEach items="${pageDTO.content}" var="hospitalRoom">-->
<!--            <a href="#" class="list-group-item list-group-item-action">-->
<!--                <div class="d-flex w-100 justify-content-between">-->
<!--                    <h5 class="mb-1">Room ${hospitalRoom.roomNumber}</h5>-->
<!--                    <small>${hospitalRoom.hospitalName}</small>-->
<!--                </div>-->
<!--                <p class="mb-1">-->
<!--                    <c:forEach items="${hospitalRoom.roomTypes}" var="roomType" varStatus="roomTypeStatus">-->
<!--                        ${roomType}-->
<!--                        <c:if test="${!roomTypeStatus.last}">, </c:if>-->
<!--                    </c:forEach>-->
<!--                </p>-->
<!--            </a>-->
<!--        </c:forEach>-->
<!--    </div>-->

    <!-- PAGINATION SECTION -->
<!--    <form>-->
<!--        <select name="pageSize" onchange="this.form.submit()">-->
<!--            <option value="5" selected>5</option>-->
<!--            <option value="10">10</option>-->
<!--            <option value="20">20</option>-->
<!--        </select>-->
<!--    <nav class="mt-2" aria-label="Page navigation example">-->
<!--        <ul class="pagination justify-content-end">-->
<!--            <li class="page-item ${isFirstPage ? 'disabled' : ''}">-->
<!--                <a class="page-link" href="?page=${previousPage}">Previous</a>-->
<!--            </li>-->
<!--            <li class="page-item disabled"><a class="page-link">${indexOfFirstElementInContent} - ${indexOfLastElementInContent} of ${totalElements}</a></li>-->
<!--            <li class="page-item ${isLastPage ? 'disabled' : ''}">-->
<!--                <a class="page-link">Next</a>-->
<!--            </li>-->
<!--        </ul>-->
<!--    </nav>-->
<!--    </form>-->

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</body>
</html>