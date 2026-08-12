Health Controller
GET localhost:8080/health



Floor Controller
GET localhost:8080/floors/
GET localhost:8080/floors/{id}
POST localhost:8080/floors/add
{
    "floorNo": 4,
    "twoWheeler": 5,
    "fourWheeler": 5
}
PUT localhost:8080/floors/{id}
{
    "floorNo": 4,
    "twoWheeler": 50,
    "fourWheeler": 5
}
DELETE localhost:8080/floors/{id}



Reservation Controller
POST localhost:8080/api/reserve
{
    "customerName": "Tano",
    "phoneNumber": "9123124567",
    "vehicleNumber": "KA05MH1233",
    "floorId": 3,
    "vehicleType": "TWO_WHEELER",
    "startTime": "2025-09-21T10:00:00",
    "endTime": "2025-09-21T12:00:00"
}
GET localhost:8080/api/availability?floorId=3&vehicleType=2&startTime=2025-09-21T10:00:00&endTime=2025-09-21T12:00:00
GET localhost:8080/api/reservations/{id}
DELETE localhost:8080/api/reservations/{id}
GET localhost:8080/api/reservations
GET localhost:8080/api/reservations/vehicle/{vehicleNumber}
GET localhost:8080/api/reservations/customer/{customerName}
GET localhost:8080/api/reservations/phone/{phoneNumber}
GET localhost:8080/api/slots/check-availability?floorId=3&slotNumber=3&startTime=2025-09-21T10:00:00&endTime=2025-09-21T12:00:00
