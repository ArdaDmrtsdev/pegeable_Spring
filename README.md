![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.0-6DB33F?style=flat&logo=springboot&logoColor=white)
![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat&logo=openjdk&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=flat&logo=postgresql&logoColor=white)

# pegeable_Spring

This is a Spring Boot REST API that lists personnel records from PostgreSQL page by page.
Instead of loading the whole table at once, each request fetches only the page it needs.
The client sends `pageNumber` (starting from 0), `pageSize`, `columnName` and `asc` to control paging and sorting.
Spring Data's `Pageable` turns these values into a limited, sorted database query.
The response contains the records as DTOs, along with the page number, page size and total record count.
