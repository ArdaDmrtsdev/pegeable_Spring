<p align="center">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/java/java-original.svg" width="60" alt="Java" />
  &nbsp;&nbsp;
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/spring/spring-original.svg" width="60" alt="Spring" />
  &nbsp;&nbsp;
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/postgresql/postgresql-original.svg" width="60" alt="PostgreSQL" />
</p>

# pegeable_Spring

This is a Spring Boot REST API that lists personnel records from PostgreSQL page by page.
Instead of loading the whole table at once, each request fetches only the page it needs.
The client sends `pageNumber` (starting from 0), `pageSize`, `columnName` and `asc` to control paging and sorting.
Spring Data's `Pageable` turns these values into a limited, sorted database query.
The response contains the records as DTOs, along with the page number, page size and total record count.
