# 🏦 Bank System

## وصف المشروع
نظام بنكي مبني باستخدام **Java وSpring Boot**، يهدف إلى إدارة العملاء والموظفين والحسابات البنكية، وتنفيذ العمليات المالية مثل الإيداع والسحب والتحويل بين الحسابات.

يدعم النظام **Authentication & Authorization** باستخدام Spring Security، بالإضافة إلى التحقق من صحة البيانات وتطبيق قواعد العمليات البنكية.


---

## التقنيات المستخدمة
- **Java 17**
- **Spring Boot**
- **Spring Security**
- **Spring Data JPA**
- **Hibernate**
- **MySQL**
- **Maven**
- **Lombok**
- **Jakarta Validation**
- **BCrypt**

---

## Model System
- **User**
- **Customer**
- **Employee**
- **Account**

---

## أهم مميزات النظام
- إدارة المستخدمين والعملاء والموظفين
- إنشاء وإدارة الحسابات البنكية
- تفعيل وحظر الحسابات
- إيداع الأموال
- سحب الأموال
- تحويل الأموال بين الحسابات
- Authentication & Authorization
- Role-Based Access Control
- تشفير كلمات المرور باستخدام **BCrypt**
- التحقق من صحة البيانات باستخدام **Validation**
- Global Exception Handling

---


| Method | Endpoint / Task 
|--------|------------------
| CRUD | User 
| CRUD | Customer 
| CRUD | Employee 
| CRUD | Account
| GET | /api/v1/customer/get 
| POST | /api/v1/customer/add 
| PUT | /api/v1/customer/update 
| DELETE | /api/v1/customer/delete 
| PUT | /api/v1/customer/deposit/{accountId}/{amount}
| PUT | /api/v1/customer/withdraw/{accountId}/{amount} 
| PUT | /api/v1/customer/transfer/{senderAccountId}/{receiverAccountId}/{amount} 
| GET | /api/v1/account/get
| POST | /api/v1/account/add 
| PUT | /api/v1/account/update/{accountId} 
| DELETE | /api/v1/account/delete/{accountId} 
| GET | /api/v1/account/get-my-account 
| GET | /api/v1/employee/get 
| POST | /api/v1/employee/add 
| PUT | /api/v1/employee/update 
| DELETE | /api/v1/employee/delete
| PUT | /api/v1/employee/active-account/{accountId} 
| PUT | /api/v1/employee/block-account/{accountId} 
| TASK | Spring Security Configuration 
| TASK | BCrypt Password Encryption 
| TASK | Input Validation 
| TASK | Global Exception Handling 
| TASK | JUnit Testing 
