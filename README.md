# CLI TEMPERATURE CONVERTER

A robust Java-based command-line tool for converting temperatures between Celsius and Fahrenheit. It uses "Sticky Loops" to ensure that a mistake in the unit doesn't force you to re-type the temperature.

## TECHNICAL SPECIFICATIONS

* VALIDATION: Nested while-loops isolate temperature and unit inputs.
* RESOURCE SAFETY: Try-with-Resources automatically manages System.in.
* BUFFER CONTROL: scan.next() clears the pipe on invalid entries to prevent infinite loops.
* UI: ANSI escape sequences provide color-coded terminal feedback.



## INSTALLATION

1. Save the source code as Main.java.
2. Compile the code:
   javac Main.java

## EXECUTION

Run the program from your terminal:
   java Main

## PROGRAM FLOW

1. START: Program enters the Main Loop.
2. INPUT TEMP: 
   - If user types a number, move to next step.
   - If user types 'exit', terminate.
   - If user types anything else, clear buffer and repeat this step.
3. INPUT UNIT: 
   - If user types 'C' or 'F', calculate result.
   - If user types 'exit', terminate.
   - If user types anything else, repeat ONLY this step.
4. REPEAT: Return to step 2.



## UI COLOR KEY

* CYAN: Headers and decorative separators.
* YELLOW: User prompts.
* RED: Error messages (Invalid numbers/units).
* GREEN: Final calculation results and exit messages.
