package utilities;

public class Time
{
  private String time;
  private int totalMinutes;

  public Time(String timeInput)
  {
    String[] timeSplit = timeInput.split(":");
    if (timeSplit.length != 2 || Integer.parseInt(timeSplit[0]) >= 24
        || Integer.parseInt(timeSplit[0]) >= 60)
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

  public Time(int totalMinutes)
  {
    if (totalMinutes < 0)
    {
      throw new IllegalArgumentException("Minutes cannot be negative.");
    }

    int hours = totalMinutes / 60;
    int remainingMinutes = totalMinutes % 60;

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
