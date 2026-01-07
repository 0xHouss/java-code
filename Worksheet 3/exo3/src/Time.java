public class Time {
  private int hours, minutes, seconds;

  public Time(int hours, int minutes, int seconds) {
    this.hours = hours;
    this.minutes = minutes;
    this.seconds = seconds;
  }

  public Time() {
    this.hours = 0;
    this.minutes = 0;
    this.seconds = 0;
  }

  public Time(Time other) {
    this.hours = other.hours;
    this.minutes = other.minutes;
    this.seconds = other.seconds;
  }

  public void setSeconds(int seconds) {
    if (seconds < 0 || seconds >= 60)
      throw new IllegalArgumentException("Seconds must be between 0 and 59");

    this.seconds = seconds;
  }

  public int getSeconds() {
    return seconds;
  }

  public void setMinutes(int minutes) {
    if (minutes < 0 || minutes >= 60)
      throw new IllegalArgumentException("Minutes must be between 0 and 59");

    this.minutes = minutes;
  }

  public int getMinutes() {
    return minutes;
  }

  public void setHours(int hours) {
    if (hours < 0 || hours >= 24)
      throw new IllegalArgumentException("Hours must be between 0 and 23");

    this.hours = hours;
  }

  public int getHours() {
    return hours;
  }

  public int toSeconds() {
    return hours * 3600 + minutes * 60 + seconds;
  }

  public Time add(Time other) {
    int totalSeconds = this.toSeconds() + other.toSeconds();
    int newHours = (totalSeconds / 3600) % 24;
    int newMinutes = (totalSeconds % 3600) / 60;
    int newSeconds = totalSeconds % 60;

    return new Time(newHours, newMinutes, newSeconds);
  }

  public Time subtract(Time other) {
    int totalSeconds = this.toSeconds() - other.toSeconds();

    if (totalSeconds < 0)
      totalSeconds += 24 * 3600;

    int newHours = (totalSeconds / 3600) % 24;
    int newMinutes = (totalSeconds % 3600) / 60;
    int newSeconds = totalSeconds % 60;

    return new Time(newHours, newMinutes, newSeconds);
  }

  public static Time fromSeconds(int totalSeconds) {
    totalSeconds = totalSeconds % (24 * 3600);
    int hours = (totalSeconds / 3600) % 24;
    int minutes = (totalSeconds % 3600) / 60;
    int seconds = totalSeconds % 60;

    return new Time(hours, minutes, seconds);
  }

  public void normalize() {
    int totalSeconds = this.toSeconds();

    this.hours = (totalSeconds / 3600) % 24;
    this.minutes = (totalSeconds % 3600) / 60;
    this.seconds = totalSeconds % 60;
  }

  public String toString() {
    return this.hours + ":" + this.minutes + ":" + this.seconds + "";
  }
}
