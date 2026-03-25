package chatbot;

public class LLMModelDetails {
    String modelName;
    double inputTokenPrice;

    double outputTokenPrice;

    double mbAttachmentPrice;

    public LLMModelDetails(String modelName, double inputTokenPrice, double outputTokenPrice, double mbAttachmentPrice) {
        this.modelName = modelName;
        this.inputTokenPrice = inputTokenPrice;
        this.outputTokenPrice = outputTokenPrice;
        this.mbAttachmentPrice = mbAttachmentPrice;
    }

    public String getModelName() {
        return modelName;
    }

    public double getInputTokenPrice() {
        return inputTokenPrice;
    }

    public double getOutputTokenPrice() {
        return outputTokenPrice;
    }

    public double getMbAttachmentPrice() {
        return mbAttachmentPrice;
    }
}

