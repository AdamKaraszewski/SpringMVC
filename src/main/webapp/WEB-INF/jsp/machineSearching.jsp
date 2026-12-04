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
    <form class="row gy-2 gx-3 align-items-center mt-2">
        <div class="col-auto">
            <input name="name" type="text" id="machineNameId" class="form-control" placeholder="machine's name"/>
        </div>
        <div class="col-auto">
            <div class="form-check">
                <input class="form-check-input" type="checkbox" name="type" value="HARVESTER" id="harvesterCheckbox" ${isHarvesterFilterSelected ? "checked" : ""}>
                <label for="harvesterCheckbox">HARVESTER</label>
            </div>
        </div>
        <div class="col-auto">
        <div class="form-check">
            <input class="form-check-input" type="checkbox" name="type" value="SPRAYER" id="sprayerCheckbox" ${isSprayerFilterSelected ? "checked" : ""}>
            <label for="sprayerCheckbox">SPRAYER</label>
        </div>
        </div>
        <div class="col-auto">
        <div class="form-check">
            <input class="form-check-input" type="checkbox" name="type" value="TRACTOR" id="tractorCheckbox" ${isTractorFilterSelected ? "checked" : ""}>
            <label for="tractorCheckbox">TRACTOR</label>
        </div>
        </div>
        <div class="col-auto">
        <div class="form-check">
            <input class="form-check-input" type="checkbox" name="type" value="UTILITY" id="utilityCheckbox" ${isUtilityFilterSelected ? "checked" : ""}>
            <label for="utilityCheckbox">UTILITY</label>
        </div>
        </div>
        <!-- this input HIDDEN is bound with page parameter. It is always 0 because we start for new Page SearchCriteria -->
        <input type="hidden" name="page" value="0">
        <!-- this input HIDDEN is bound with pageSize parameter. SearchCriteria -->
        <input type="hidden" name="size" value="${selectedPageSize}">
        <!-- SUBMIT BUTTON -->
        <div class="col-auto">
        <input type="submit" class="btn btn-primary" value="Search" />
        </div>
    </form>

    <!-- DISPLAY CONTENT SECTION -->
    <div class="list-group">
        <c:forEach items="${content}" var="machine">
            <a href="#" class="list-group-item list-group-item-action">
                <div class="d-flex w-100 justify-content-between">
                    <h5 class="mb-1">${machine.name}</h5>
                    <span class="badge text-bg-primary rounded-pill">${machine.type}</span>
                </div>
                <p class="mb-1">Some placeholder content in a paragraph.</p>
            </a>
        </c:forEach>
    </div>

    <!-- PAGINATION SECTION -->
    <nav class="mt-2" aria-label="Page navigation example">
        <ul class="pagination justify-content-end">
            <li class="page-item ${isFirstPage ? 'disabled' : ''}">
                <a class="page-link" href="${isFirstPage ? '' : prevPageLink}"> Previous</a>
            </li>
            <li class="page-item">
                <a class="page-link">
                    [ ${indexOfFirstElement} - ${indexOfLastElement} ] / ${totalElements}
            </a>
            </li>
            <li class="page-item ${isLastPage ? 'disabled' : ''}">
                <a class="page-link" href="${isLastPage ? '' : nextPageLink}">Next</a>
            </li>
        </ul>
    </nav>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</body>
</html>