import java.util.ArrayList;
import java.util.Arrays;

public class BusDatabase {
    private ArrayList<Bus> buses;

    public BusDatabase() {
        buses = new ArrayList<>();

        // Sample routes (list of stops in order)
       buses.add(new Bus(
    "Ena Transport",
    new ArrayList<>(Arrays.asList("Dhaka", "Sylhet", "Mymensingh", "Netrokona", "Haluaghat")),
    true,
    40.0
));

buses.add(new Bus(
    "Shyamoli NR Travels",
    new ArrayList<>(Arrays.asList("Dhaka", "Bogura", "Rangpur", "Dinajpur", "Kolkata", "Cox’s Bazar")),
    true,
    40.0
));

buses.add(new Bus(
    "Green Line Paribahan",
    new ArrayList<>(Arrays.asList("Dhaka", "Chittagong", "Cox’s Bazar", "Sylhet", "Kolkata")),
    true,
    40.0
));

buses.add(new Bus(
    "Shohagh Paribahan",
    new ArrayList<>(Arrays.asList("Dhaka", "Jessore", "Khulna", "Benapole", "Chittagong", "Cox’s Bazar")),
    true,
    40.0
));

buses.add(new Bus(
    "Hanif Enterprise",
    new ArrayList<>(Arrays.asList("Dhaka", "Cox’s Bazar", "Chittagong", "Sylhet", "Rajshahi", "Khulna", "Rangpur", "Chuadanga", "Kushtia", "Nilphamari")),
    true,
    40.0
));

buses.add(new Bus(
    "Desh Travels",
    new ArrayList<>(Arrays.asList("Dhaka", "Rajshahi", "Khulna", "Chittagong", "Cox’s Bazar")),
    true,
    40.0
));

buses.add(new Bus(
    "Nabil Paribahan",
    new ArrayList<>(Arrays.asList("Dhaka", "Rajshahi", "Chapainawabganj", "Bogura", "Rangpur", "Syedpur")),
    true,
    40.0
));

buses.add(new Bus(
    "London Express",
    new ArrayList<>(Arrays.asList("Dhaka", "Cox’s Bazar", "Chittagong", "Kuakata")),
    true,
    40.0
));

buses.add(new Bus(
    "Eagle Paribahan",
    new ArrayList<>(Arrays.asList("Dhaka", "Jessore", "Khulna", "Benapole")),
    true,
    40.0
));

buses.add(new Bus(
    "Tapan Paribahan",
    new ArrayList<>(Arrays.asList("Dhaka", "Pirojpur", "Barishal", "Kuakata", "Jhalokathi")),
    true,
    40.0
));
  buses.add(new Bus(
    "Achim Paribahan",
    new ArrayList<>(Arrays.asList(
        "Gabtoli", "Technical", "Ansar Camp", "Mirpur 1", "Sony Cinema Hall",
        "Mirpur 2", "Mirpur 10", "Mirpur 11", "Purobi", "Kalshi", "ECB Square",
        "MES", "Shewra", "Kuril Bishwa Road", "Jamuna Future Park", "Bashundhara",
        "Nadda", "Notun Bazar", "Bashtola", "Shahjadpur", "Uttar Badda",
        "Badda", "Madhya Badda", "Merul", "Rampura Bridge", "Banasree",
        "Demra Staff Quarter"
    )),
    false,
    5.0
));
buses.add(new Bus(
    "Raida",
    new ArrayList<>(Arrays.asList(
        "Postagola", "Dholairpar", "Jatrabari", "Janapath Moor", "Sayedabad",
        "Mugdapara", "Bashabo", "Khilgaon", "Malibagh Railgate", "Rampura Bazar",
        "Rampura Bridge", "Merul", "Badda", "Uttar Badda", "Bashtola",
        "Notun Bazar", "Nadda", "Bashundhara", "Jamuna Future Park", "Kuril Chourasta",
        "Kuril Bishwa Road", "Khilkhet", "Airport", "Jashimuddin (Uttara)",
        "Rajlakshmi", "Azampur", "House Building", "Dia Bari"
    )),
    false,
    7.0
));


buses.add(new Bus(
    "Baishakhi",
    new ArrayList<>(Arrays.asList(
        "Savar", "Hemayetpur", "Amin Bazar", "Gabtoli", "Technical",
        "Kallyanpur", "Shyamoli", "Shishu Mela", "Agargaon", "Bijoy Sarani",
        "Jahangir Gate", "Mohakhali", "Gulshan 1", "Badda Link Road",
        "Bashtola", "Uttar Badda", "Notun Bazar"
    )),
    false,
    6.0
));
buses.add(new Bus(
    "Balaka",
    new ArrayList<>(Arrays.asList(
        "Sayedabad", "Manik Nagar", "TT Para – Kamalapur", "Malibagh Moor", "Mouchak",
        "Mogbazar", "Satrasta", "Nabisco", "Mohakhali", "Chairman Bari", "Banani",
        "Kakali", "Staff Road", "MES", "Shewra", "Kuril Bishwa Road", "Khilkhet",
        "Airport", "Jashimuddin (Uttara)", "Rajlakshmi", "Azampur", "House Building",
        "Abdullahpur", "Tongi", "Station Road", "Mill Gate", "Board Bazar",
        "Gazipur Bypass", "Gazipur Chourasta"
    )),
    false,
    4.0
));

buses.add(new Bus(
    "Agradut",
    new ArrayList<>(Arrays.asList(
        "Savar", "Hemayetpur", "Amin Bazar", "Gabtoli", "Technical",
        "Kallyanpur", "Shyamoli", "Shishu Mela", "Agargaon", "Zia Uddyan",
        "Bijoy Sarani", "Jahangir Gate", "Mohakhali", "Wireless",
        "Gulshan 1", "Badda Link Road", "Bashtola", "Shahjadpur",
        "Uttar Badda", "Notun Bazar"
    )),
    false,
    9.0
));
buses.add(new Bus(
    "Ramjan",
    new ArrayList<>(Arrays.asList(
        "Gabtoli", "Technical", "Kallyanpur", "Shyamoli", "Shishu Mela",
        "College Gate", "Asad Gate", "Mohammadpur", "Shankar", "Star Kabab",
        "Dhanmondi 15", "Jigatola", "City College", "Science Lab", "Bata Signal",
        "Shahbag", "Matsya Bhaban", "Kakrail", "Shantinagar", "Malibagh Moor",
        "Mouchak", "Malibagh Railgate", "Hazipara", "Rampura Bazar",
        "Rampura Bridge", "Banasree", "Demra Staff Quarter"
    )),
    false,
    .0
));

buses.add(new Bus(
    "Airport Bangabandhu Avenue Transport",
    new ArrayList<>(Arrays.asList(
        "Fulbaria", "Golap Shah Mazar", "GPO", "Paltan", "Press Club",
        "High Court", "Matsya Bhaban", "Shahbag", "Bangla Motor",
        "Kawran Bazar", "Farmgate", "Bijoy Sarani", "Jahangir Gate",
        "Mohakhali", "Chairman Bari", "Sainik Club", "Banani", "Kakali",
        "Staff Road", "MES", "Shewra", "Kuril Bishwa Road", "Khilkhet",
        "Airport", "Jashimuddin (Uttara)", "Rajlakshmi", "Azampur",
        "House Building", "Abdullahpur"
    )),
    false,
    5.0
));
buses.add(new Bus(
    "Ajmeri Glory",
    new ArrayList<>(Arrays.asList(
        "Sadarghat", "Ray Saheb Bazar", "Naya Bazar", "Golap Shah Mazar",
        "GPO", "Paltan", "Kakrail", "Shantinagar", "Malibagh Moor",
        "Mouchak", "Nabisco", "Mohakhali", "Sainik Club", "Banani",
        "Kakali", "Staff Road", "MES", "Shewra", "Kuril Bishwa Road",
        "Khilkhet", "Airport", "Jashimuddin (Uttara)", "Rajlakshmi",
        "Azampur", "House Building", "Abdullahpur", "Tongi", "Station Road",
        "Mill Gate", "Board Bazar", "Gazipur Bypass", "Konabari", "Chandra"
    )),
    false,
    7.0
));
buses.add(new Bus(
    "Bhuiyan Paribahan",
    new ArrayList<>(Arrays.asList(
        "Japan Garden City", "Ring Road", "Adabor", "Shyamoli", "Shishu Mela",
        "Agargaon", "Zia Uddyan", "Bijoy Sarani", "Old Airport", "Jahangir Gate",
        "Mohakhali", "Chairman Bari", "Sainik Club", "Kakali", "Banani",
        "Staff Road", "MES", "Shewra", "Kuril Bishwa Road", "Khilkhet",
        "Airport", "Jashimuddin (Uttara)", "Rajlakshmi", "Azampur",
        "House Building", "Abdullahpur"
    )),
    false,
    5.0
));

buses.add(new Bus(
    "Victor Classic",
    new ArrayList<>(Arrays.asList(
        "Sadarghat", "Ray Saheb Bazar", "Naya Bazar", "Golap Shah Mazar",
        "GPO", "Gulistan","Paltan", "Kakrail", "Shantinagar", "Malibaag Moor",
        "Mouchak", "Malibagh Railgate", "Hazipara", "Rampura Bazar",
        "Rampura Bridge", "Merul Badda", "Badda", "Shahjadpur",
        "Bashtola", "Notun Bazar", "Nadda", "Bashundhara",
        "Jamuna Future Park", "Kuril Bishwa Road"
    )),
    false,
    5.0
));

    }

    public ArrayList<Bus> getAllBuses() {
        return buses;
    }

    /**
     * Search buses that contain both fromStop and toStop in their route.
     * This search is case-insensitive and returns buses where both stops exist
     * (order may be from->to or to->from, but caller can interpret).
     */
    public ArrayList<Bus> searchBus(String fromStop, String toStop) {
        ArrayList<Bus> result = new ArrayList<>();
        if (fromStop == null || toStop == null) return result;
        String f = fromStop.trim().toLowerCase();
        String t = toStop.trim().toLowerCase();

        for (Bus b : buses) {
            ArrayList<String> route = b.getRoute();
            int fi = -1, ti = -1;
            for (int i = 0; i < route.size(); i++) {
                String s = route.get(i);
                if (s != null) {
                    String sl = s.trim().toLowerCase();
                    if (fi == -1 && sl.equals(f)) fi = i;
                    if (ti == -1 && sl.equals(t)) ti = i;
                }
            }
            if (fi != -1 && ti != -1) {
                // both stops present (could be any order)
                result.add(b);
            }
        }
        return result;
    }
}
