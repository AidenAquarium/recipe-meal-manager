package utilities;

public class Time
{
  private String time;
  private int totalMinutes;

  public Time(String timeInput)
  {
    if (timeInput.equals("") || timeInput.length() <= 3)
    {
      time = "";
      totalMinutes = -1;
      return;
    }
    String[] timeSplit = timeInput.split(":");
    String hours = timeSplit[0];
    String minutes = timeSplit[1];
    if (timeSplit.length != 2 || Integer.parseInt(hours) >= 24 || Integer.parseInt(minutes) >= 60
        || !(hours.length() != 2 || hours.length() != 1) || minutes.length() != 2)
    {
      time = "";
      totalMinutes = -1;
    }
    else
    {
      time = timeInput;
      totalMinutes = (Integer.parseInt(timeSplit[0]) * 60) + Integer.parseInt(timeSplit[1]);
    }
  }

  public Time(final int totalMinutes)
  {
    int temp = totalMinutes;
    if (totalMinutes < 0)
    {
      temp = 1440 + totalMinutes;
    }

    int hours = temp / 60;
    int remainingMinutes = temp % 60;

    this.time = String.format("%02d:%02d", hours, remainingMinutes);
    this.totalMinutes = totalMinutes;
  }

  public int getMinutes()
  {
    return totalMinutes;
  }

  public String getTime()
  {
    return time;
  }

  public String toString()
  {
    return time;
  }
}
