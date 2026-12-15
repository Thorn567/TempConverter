import java.util.Scanner;

enum TempType {
  celsius, fahrenheit, kelvin, rankine, reamur, romer, delisle, newtons, none
}

class TempConverter {
  public static void main(String[] args) {
    TempType startTempType;
    TempType endTempType;
    float temp;

    Scanner myScanner = new Scanner(System.in);

    System.out.print("Choose a starting temperature type (Celsius / Fahrenheit / Kelvin / Rankine / Reamur / Romer / Delisle / Newtons): ");
    String startInput = myScanner.nextLine().trim().toLowerCase();

    try {
      startTempType = TempType.valueOf(startInput);
    } catch (IllegalArgumentException e) {
      System.out.println("Invalid TempType");
      startTempType = TempType.none;
    }

    System.out.print("Choose an ending temperature type (Celsius / Fahrenheit / Kelvin / Rankine / Reamur / Romer / Delisle / Newtons): ");
    String endInput = myScanner.nextLine().trim().toLowerCase();

    try {
      endTempType = TempType.valueOf(endInput);
    } catch (IllegalArgumentException e) {
      System.out.println("Invalid TempType");
      endTempType = TempType.none;
    }

    System.out.print("What temperature is it in " + startInput + ": ");
    String tempInput = myScanner.nextLine().trim().toLowerCase();

    try {
      temp = Float.parseFloat(tempInput);
    } catch (NumberFormatException e) {
      System.out.println("Invalid temperature");
      temp = 0;
    }

    myScanner.close();

    convert(startTempType, temp, endTempType);
  }
  private static void display(TempType endTempType, float finaleTemp) {
    System.out.println("Your ending temperature in " + endTempType + " is: " + finaleTemp);
  }
  private static void convert(TempType start, float temp, TempType end) {
    float utilTemp;
    float finalTemp;
    switch (start) {
      case celsius:
      utilTemp = temp;
      break;
      case fahrenheit:
      utilTemp = (temp - 32.0f) * 5.0f / 9.0f;
      break;
      case kelvin:
      utilTemp = temp - 273.15f;
      break;
      case rankine:
      utilTemp = (temp - 491.67f) * 5.0f / 9.0f;
      break;
      case reamur:
      utilTemp = temp * 1.25f;
      break;
      case romer:
      utilTemp = (temp - 7.5f) * 40.0f / 21.0f;
      break;
      case delisle:
      utilTemp = (150 - temp) * 2.0f / 3.0f;
      break;
      case newtons:
      utilTemp = temp * 100.0f / 33.0f;
      break;
      default:
      utilTemp = 0;
      System.out.println("Oops, looks like you messed up");
      return;
    }


    switch (end) {
      case celsius:
      display(end, utilTemp);
      break;
      case fahrenheit:
      finalTemp = (utilTemp * 1.8f) + 32.0f;
      display(end, finalTemp);
      break;
      case kelvin:
      finalTemp = utilTemp + 273.15f;
      display(end, finalTemp);
      break;
      case rankine:
      finalTemp = (utilTemp * 1.8f) + 491.67f;
      display(end, finalTemp);
      break;
      case reamur:
      finalTemp = utilTemp * 0.80f;
      display(end, finalTemp);
      break;
      case romer:
      finalTemp = (utilTemp * 21.0f / 40.0f + 7.5f);
      display(end, finalTemp);
      break;
      case delisle:
      finalTemp = 150 - 1.5f * utilTemp;
      display(end, finalTemp);
      break;
      case newtons:
      finalTemp = utilTemp * 33.0f / 100.0f;
      display(end, finalTemp);
      break;
      default:
      finalTemp = 0;
      display(end, finalTemp);
      return;
    }
  }  


  
}