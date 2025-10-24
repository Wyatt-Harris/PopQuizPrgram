public class Graduate{
    private String name;
    private String phoneNum;
    private String email;
    private String companyName;
    private String jobTitle;
    private int gradYear;
    private String instagramHandle;


    public Graduate(){}

    public Graduate(String name){
        this.name = name;
    }

    public Graduate(String name, String phoneNum, String email, String companyName, String jobTitle, int gradYear, String instagramHandle){
        this.name = name;
        this.phoneNum = phoneNum;
        this.email = email;
        this.companyName = companyName;
        this.jobTitle = jobTitle;
        this.gradYear = gradYear;
        this.instagramHandle = instagramHandle;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setPhone(String phoneNum){
        this.phoneNum = phoneNum;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setCompany(String companyName){
        this.companyName = companyName;
    }
    public void setJobTitle( String jobTitle){
        this.jobTitle = jobTitle;
    }
    public void setGradYear(int gradYear){
        this.gradYear = gradYear;
    }
    public void setInstagramHandle(String instagramHandle){
        this.instagramHandle = instagramHandle;
    }
    
    @Override
    public String toString() {
        return "Graduate{name='" + name + "', phone='" + phoneNum + "', email='" + email + "', company='" + companyName + "', jobTitle='" + jobTitle + "', gradYear=" + gradYear + ", instagram='" + instagramHandle + "'}";
    }
    

}
