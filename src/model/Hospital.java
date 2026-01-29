package model;

public class Hospital {

    // -------- Basic Information Panel --------
    private String hospitalName;
    private String registrationNumber;
    private String hospitalType;
    private String hospitalCategory;
    private String establishmentDate;

    // -------- Contact Panel --------
    private String email;
    private String contactNumber;
    private String alternateContactNumber;
    private String websiteUrl;

    // -------- Address Panel --------
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String pinCode;
    private String country;

    // -------- Owner Panel --------
    private String adminName;
    private String designation;
    private String adminContactNumber;
    private String adminEmail;
    private String aadhaarNumber;

    // -------- Security Panel --------
    private String username;
    private String password;

    // -------- Getters & Setters --------

    public String getHospitalName() { return hospitalName; }
    public void setHospitalName(String hospitalName) { this.hospitalName = hospitalName; }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }

    public String getHospitalType() { return hospitalType; }
    public void setHospitalType(String hospitalType) { this.hospitalType = hospitalType; }

    public String getHospitalCategory() { return hospitalCategory; }
    public void setHospitalCategory(String hospitalCategory) { this.hospitalCategory = hospitalCategory; }

    public String getEstablishmentDate() { return establishmentDate; }
    public void setEstablishmentDate(String establishmentDate) { this.establishmentDate = establishmentDate; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public String getAlternateContactNumber() { return alternateContactNumber; }
    public void setAlternateContactNumber(String alternateContactNumber) { this.alternateContactNumber = alternateContactNumber; }

    public String getWebsiteUrl() { return websiteUrl; }
    public void setWebsiteUrl(String websiteUrl) { this.websiteUrl = websiteUrl; }

    public String getAddressLine1() { return addressLine1; }
    public void setAddressLine1(String addressLine1) { this.addressLine1 = addressLine1; }

    public String getAddressLine2() { return addressLine2; }
    public void setAddressLine2(String addressLine2) { this.addressLine2 = addressLine2; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getPinCode() { return pinCode; }
    public void setPinCode(String pinCode) { this.pinCode = pinCode; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getAdminName() { return adminName; }
    public void setAdminName(String adminName) { this.adminName = adminName; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getAdminContactNumber() { return adminContactNumber; }
    public void setAdminContactNumber(String adminContactNumber) { this.adminContactNumber = adminContactNumber; }

    public String getAdminEmail() { return adminEmail; }
    public void setAdminEmail(String adminEmail) { this.adminEmail = adminEmail; }

    public String getAadhaarNumber() { return aadhaarNumber; }
    public void setAadhaarNumber(String aadhaarNumber) { this.aadhaarNumber = aadhaarNumber; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
