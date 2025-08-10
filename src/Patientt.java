import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Patientt implements Comparable<Patientt> {
	
    private int Id;
	private String completeName;
	private String birthDay;
	private String phoneNumber;
	private String adress;
	private String motiveOfVisit;
	private Date exitTime;
	private Date arrivalTime;
    private Date entryTime; // New variable for arrival date
	private Date processingTime;

	public Patientt() {

		this.Id = Id;
		this.completeName = "";
		this.birthDay = "";
		this.phoneNumber = "";
		this.adress = "";
		this.motiveOfVisit = "";
		this.entryTime = null;
		this.processingTime = null;
	}

	public Patientt(int Id, String completeName, String birthDay, String phoneNumber, String adress, String motiveOfVisit) {

		this.Id = Id;
		this.completeName = completeName;
		this.birthDay = birthDay;
		this.phoneNumber = phoneNumber;
		this.adress = adress;
		this.motiveOfVisit = motiveOfVisit;
		this.entryTime = new Date();
	}
    public Date getEntryTime() {
        return entryTime;
    }

    public Date getProcessingTime() {
        return processingTime;
    }

    public void setProcessingTime(Date processingTime) {
        this.processingTime = processingTime;
    }
	
	public Date getHoraLlegada() {
		return arrivalTime;
	}

	public void setHoraLlegada(Date arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	public Date getHoraSalida() {
		return exitTime;
	}

	public void setHoraSalida(Date exitTime) {
		this.exitTime = exitTime;
	}
	
	
	public int getId() {
		return Id;
	}

	public String getCompleteName() {
		return completeName;
	}

	public void setCompleteName(String completeName) {
		this.completeName = completeName;
	}

	public String getBirthDay() {
		return birthDay;
	}

	public void setBirthDay(String birthDay) {
		this.birthDay = birthDay;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getAdress() {
		return adress;
	}

	public void setAdress(String adress) {
		this.adress = adress;
	}

	public String getMotiveOfVisit() {
		return motiveOfVisit;
	}

	public void setMotiveOfVisit(String motiveOfVisit) {
		this.motiveOfVisit = motiveOfVisit;
	}

	@Override
	public String toString() {
		return "\n"+ "ID: " + Id + " Name: " + completeName + ", Birthday: " + birthDay + ", Phone number: " + phoneNumber
				+ ", Address: " + adress + ", Motive of visit: " + motiveOfVisit;
	}
    public int compareTo(Patientt other) {
        // Compare by age
        return Integer.compare(this.calculateAge(), other.calculateAge());
    }
    public int calculateAge() {
        // Implements the logic to calculate age based on the birth date
        // You can use the current date and birth date to calculate the age.
        // Here is a simple example assuming the birth date is a String in the "dd/MM/yyyy" format.
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        try {
            Date birthDate = dateFormat.parse(this.birthDay);
            Date currentDate = new Date();
            long ageInMillis = currentDate.getTime() - birthDate.getTime();
            return (int) (ageInMillis / (365 * 24 * 60 * 60 * 1000));
        } catch (Exception e) {
            e.printStackTrace();
            return 0; // Error handling
        }
    }
}