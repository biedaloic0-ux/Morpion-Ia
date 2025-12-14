package ai;

public class AiMoveService {

    private final IAServiceInterface aiService;
    private final char aiSymbol;

    public AiMoveService(IAServiceInterface aiService, char aiSymbol) {
        this.aiService = aiService;
        this.aiSymbol = aiSymbol;
    }

   
    public int[] getAiMove(Board board) throws Exception {

        // Construire le prompt à envoyer
        String prompt = buildPromptForAi(board);

        
        String json = aiService.askAi(prompt);

        
        String content = extractContentFromJson(json);

        // coordonee (x,y)
        return parseMoveFromContent(content);
    }

   
    private String buildPromptForAi(Board board) {
        StringBuilder sb = new StringBuilder();

        sb.append("Tu joues au morpion.\n");
        sb.append("Voici le plateau actuel :\n");

        char[][] grid = board.getGrid();

        for (int i = 0; i < 3; i++) {
            sb.append("[");
            sb.append(grid[i][0] == ' ' ? '.' : grid[i][0]).append(" ");
            sb.append(grid[i][1] == ' ' ? '.' : grid[i][1]).append(" ");
            sb.append(grid[i][2] == ' ' ? '.' : grid[i][2]);
            sb.append("] (ligne ").append(i).append(")\n");
        }

        sb.append("Tu joues avec '").append(aiSymbol).append("'.\n");
        sb.append("Réponds STRICTEMENT sous la forme row,col\n");

        return sb.toString();
    }

  
    private String extractContentFromJson(String json) {
        String marker = "\"content\":\"";
        int start = json.indexOf(marker);
        if (start == -1) return "";

        start += marker.length();

        int end = json.indexOf("\"", start);
        if (end == -1) end = json.length();

        return json.substring(start, end).replace("\\n", "\n");
    }

    
    private int[] parseMoveFromContent(String content) {

        for (String part : content.split("[^0-9,]")) {
            part = part.trim();

            if (part.matches("[0-2],[0-2]")) {
                String[] bits = part.split(",");
                int row = Integer.parseInt(bits[0]);
                int col = Integer.parseInt(bits[1]);
                return new int[] { row, col };
            }
        }

        return null; // 
    }
}
