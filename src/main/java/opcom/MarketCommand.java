package opcom;

import fileio.CommandInput;
import java.util.List;

public interface MarketCommand {
  /**
   * Executes a command and adds the result event to the output list
   * @param cmd the input command
   * @param events the list of output events
   */
  void execute(CommandInput cmd, List<OutputEvent> events);
}
