This project provides a brief understanding of CRUD operations using Spring Boot, MySQL database, and Postman for testing the APIs.



add supplier :
   
   post request : http://localhost:8081/api/addSupplier
   
   {
    "suppName": "ISRO",
    "location": "India",
    "details": "Spacecraft and components"
    }
---------------------------------------------------  
add suppliers (post request) : http://localhost:8081/api/addSuppliers    

[{
    "suppName": "ISRO",
    "location": "India",
    "details": "Spacecraft and components"
},
{
    "suppName": "Tata",
    "location": "India",
    "details": "Commercial vehicles"
}
]
----------------------------------------------------
update supplier : put request : http://localhost:8081/api/update

{
    "suppId": 10,
    "suppName": "Tayota",
    "location": "Japan",
    "details": "SUVs and Crossovers"
}

# The remaining requests can be easily sent using the Postman tool.
