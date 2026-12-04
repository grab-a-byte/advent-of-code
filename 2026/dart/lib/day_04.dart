import 'dart:convert';

int partOne(String input) {
  return LineSplitter.split(input).map(solveBarcode).reduce((a, b) => a + b);
}

int partTwo(String input) {
  String cleanedInput = input
      .split('\n')
      .map((line) => line.trim())
      .where((line) => line.isNotEmpty)
      .join('');

  return solveBarcode(cleanedInput);
}

int solveBarcode(String barcode) {
  for (int ic = 1; ic <= barcode.length; ic++) {
    List<String?> generated = List.filled(ic, null);

    bool found = true;
    for (int index = 0; index < barcode.length; index++) {
      final barcodeColor = barcode[index];
      if (barcodeColor == "?") continue;

      int instructionIndex = index % ic;
      final foundColor = generated[instructionIndex];
      if (foundColor != null && foundColor != barcodeColor) {
        found = false;
        break;
      }

      generated[instructionIndex] = barcodeColor;
    }

    if (found) return ic;
  }

  throw Exception("No solvable barcode");
}
