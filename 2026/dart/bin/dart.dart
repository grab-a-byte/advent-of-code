import 'dart:io';

import 'package:dart/day_04.dart' as day_04;

void main(List<String> arguments) async {
  final file4 = File('inputs/day_04.txt');
  var input4 = await file4.readAsString();

  final result4 = day_04.partOne(input4);
  final result4_2 = day_04.partTwo(input4);
  print(result4);
  print(result4_2);
}
