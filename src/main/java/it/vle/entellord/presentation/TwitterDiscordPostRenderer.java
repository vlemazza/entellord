package it.vle.entellord.presentation;

import it.vle.entellocore.model.post.ExtractedPost;
import it.vle.entellocore.model.post.ExtractedPostTwitter;
import net.dv8tion.jda.api.EmbedBuilder;

import java.util.Objects;

public class TwitterDiscordPostRenderer implements DiscordPostRenderer {

    @Override
    public boolean supports(ExtractedPost post) {
        return post instanceof ExtractedPostTwitter;
    }

    @Override
    public void render(ExtractedPost post, EmbedBuilder embed) {
        ExtractedPostTwitter twitter = (ExtractedPostTwitter) post;

        embed.setAuthor(
                twitter.getAuthor(),
                twitter.getUrlProfile(),
                twitter.getProfileImageUrl()
        );

        if (!Objects.equals(twitter.getReplyCount(), "null")) {
            embed.addField("Reply", twitter.getReplyCount(), true);
        }
        if (!Objects.equals(twitter.getRetweetCount(), "null")) {
            embed.addField("Retweet", twitter.getRetweetCount(), true);
        }
        if (!Objects.equals(twitter.getQuoteCount(), "null")) {
            embed.addField("Quote", twitter.getQuoteCount(), true);
        }
        if (!Objects.equals(twitter.getViewCount(), "null")) {
            embed.addField("Views", twitter.getViewCount(), true);
        }
    }

}
