package Week03;


public class MyTime {
    private int hour;
    private int min;

    public MyTime(int hour, int min) {
        this.hour = hour;
        this.min = min;

        if (!isValid()) {
            this.hour = 0;
            this.min = 0;
        }
    }

    public MyTime(String time) {
        String[] tokens = time.split(":");
        if (tokens[1].length() <= 2) { // just Number, assume 24h
            this.hour = Integer.parseInt(tokens[0]);
            this.min = Integer.parseInt(tokens[1]);
        }
        else { //more than 2 assume 12h where last 2 are pm/am
            int start = 0;
            int end = 0;
            if (tokens[1].length() == 3) {
                start = 1;
                end = 3;
            } else {
                start = 2;
                end = 4;
            }
            String indicator = tokens[1].substring(start, end);
            this.min = Integer.parseInt(tokens[1].substring(0, start));
            if (indicator.equals("PM")) {
                this.hour = Integer.parseInt(tokens[0]);
                if (this.hour < 12) {
                    this.hour += 12;
                }
            } else {
                this.hour = Integer.parseInt(tokens[0]);
            }
        }

        if (!isValid()) {
            this.hour = 0;
            this.min = 0;
        }
    }

    public boolean isValid() {
        if (this.hour < 0 || this.hour > 23) {
            return false;
        }
        if (this.min < 0 || this.min > 59) {
            return false;
        }
        return true;
    }



    public String get12hour() {
        String timeStr = "";
        if (this.hour == 12) {
            timeStr = this.hour + ":" + this.min + "pm";
        } else if (this.hour < 12) {
            timeStr = this.hour + ":" + this.min + "pm";

        } else {
            int t = this.hour - 12;
            timeStr = t + ":" + this.min + "pm";
        }
        return timeStr;
    }


    public String get24hour() {
        String timeStr = this.hour + ":" + this.min;
        return timeStr;
    }

    // --------

    static void main() {
        MyTime a = new MyTime(14,26);
        MyTime b = new MyTime(8,11);
        MyTime c = new MyTime(12,49);

        MyTime d = new MyTime("10:12");
        MyTime e = new MyTime("26:59");
        MyTime f = new MyTime("11:62");

        System.out.println(a.get12hour());
        System.out.println(b.get12hour());
        System.out.println(c.get12hour());
        System.out.println(a.get24hour());
        System.out.println(b.get24hour());
        System.out.println(c.get24hour());
        System.out.println(d.get12hour());
        System.out.println(e.get12hour());
        System.out.println(f.get12hour());


    }

}
