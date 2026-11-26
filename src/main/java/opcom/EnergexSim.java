package opcom;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import fileio.CommandInput;

import java.util.ArrayList;
import java.util.List;

public final class EnergexSim {
  private final ObjectMapper mapper;
  private final SimulationClock clock;
  private final MarketCommand importCommand;
  private final MarketCommand patchCommand;
  private final MarketCommand getCommand;

  public EnergexSim(final MarketDataRepository repository, final ObjectMapper mapper) {
    this.mapper = mapper;
    this.clock = new SimulationClock();
    final TemplateLoader templateLoader = new TemplateLoader(mapper);
    this.importCommand = new IngestCommand("import", repository, templateLoader);
    this.patchCommand = new IngestCommand("patch", repository, templateLoader);
    this.getCommand = new GetCommand(repository);
  }

  /**
   * Executes all input commands in order and writes resulting events to output.
   *
   * @param commands the list of commands to run
   * @param output   the JSON array where output events are serialized
   */
  public void run(final List<CommandInput> commands, final ArrayNode output) {
    final List<OutputEvent> events = new ArrayList<>();

    for (final CommandInput cmd : commands) {
      switch (cmd.getCommand()) {
        case "startImport" -> clock.startImport(cmd.getTimestamp());
        case "stopImport" -> clock.stopImport(cmd.getTimestamp());
        case "import" -> {
          clock.advanceTo(cmd.getTimestamp());
          if (clock.isImportActive()) {
            importCommand.execute(cmd, events);
          }
        }
        case "patch" -> {
          clock.advanceTo(cmd.getTimestamp());
          patchCommand.execute(cmd, events);
        }
        case "get" -> {
          clock.advanceTo(cmd.getTimestamp());
          getCommand.execute(cmd, events);
        }
        default -> {
        }
      }
    }

    for (final OutputEvent event : events) {
      output.add(mapper.valueToTree(event));
    }
  }
}
